package com.alizadeturkan.dashly.presentation.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
private const val MIN_PASSWORD_LENGTH = 6
// registerSchema.ts-dəki z.string().min(2)-yə uyğunlaşdırıldı
private const val MIN_NAME_LENGTH = 2

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, nameError = null, generalError = null) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, emailError = null, generalError = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, passwordError = null, generalError = null) }
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword, confirmPasswordError = null, generalError = null) }
    }

    fun onRegisterClick(onSuccess: () -> Unit) {
        val validated = validate(_uiState.value)
        _uiState.value = validated

        if (validated.hasFieldErrors) return // network çağırışına getmir, user əvvəl formu düzəltməlidir

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, generalError = null) }

            when (val result = authRepository.register(
                name = validated.name,
                email = validated.email,
                password = validated.password
            )) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                    onSuccess()
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(isLoading = false, generalError = result.message) }
                }
                is Resource.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    private fun validate(state: RegisterUiState): RegisterUiState {
        val nameError = when {
            state.name.isBlank() -> "Ad boş ola bilməz"
            state.name.length < MIN_NAME_LENGTH -> "Ad ən azı $MIN_NAME_LENGTH simvol olmalıdır"
            else -> null
        }

        val emailError = when {
            state.email.isBlank() -> "Email boş ola bilməz"
            !EMAIL_REGEX.matches(state.email) -> "Email formatı yanlışdır"
            else -> null
        }

        val passwordError = when {
            state.password.isBlank() -> "Şifrə boş ola bilməz"
            state.password.length < MIN_PASSWORD_LENGTH -> "Şifrə ən azı $MIN_PASSWORD_LENGTH simvol olmalıdır"
            else -> null
        }

        val confirmPasswordError = when {
            state.confirmPassword.isBlank() -> "Şifrəni təsdiqləyin"
            state.confirmPassword != state.password -> "Şifrələr uyğun gəlmir"
            else -> null
        }

        return state.copy(
            nameError = nameError,
            emailError = emailError,
            passwordError = passwordError,
            confirmPasswordError = confirmPasswordError
        )
    }
}