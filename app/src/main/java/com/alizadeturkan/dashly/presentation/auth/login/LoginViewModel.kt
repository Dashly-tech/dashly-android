package com.alizadeturkan.dashly.presentation.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.usecase.auth.LoginUseCase
import com.alizadeturkan.dashly.domain.usecase.auth.validation.ValidateEmail
import com.alizadeturkan.dashly.domain.usecase.auth.validation.ValidatePassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val validateEmail: ValidateEmail,
    private val validatePassword: ValidatePassword
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEvent(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.EmailChanged -> {
                _uiState.update {
                    it.copy(email = event.email, emailError = null)
                }
            }
            is LoginUiEvent.PasswordChanged -> {
                _uiState.update {
                    it.copy(password = event.password, passwordError = null)
                }
            }
            is LoginUiEvent.LoginClicked -> {
                submitData()
            }
            is LoginUiEvent.ErrorDismissed -> {
                _uiState.update {
                    it.copy(errorMessage = null)
                }
            }
        }
    }

    private fun submitData() {
        val currentState = _uiState.value

        val emailResult = validateEmail(currentState.email)
        val passwordResult = validatePassword(currentState.password)

        val hasError = listOf(emailResult, passwordResult).any { !it.successful }

        if (hasError) {
            val isAllBlank = currentState.email.isBlank() && currentState.password.isBlank()

            _uiState.update {
                it.copy(
                    emailError = emailResult.errorMessage,
                    passwordError = passwordResult.errorMessage,
                    errorMessage = if (isAllBlank) "Please fill in all fields" else null
                )
            }
            return
        }

        loginUseCase(currentState.email, currentState.password)
            .onEach { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiState.update {
                            it.copy(isLoading = true, errorMessage = null)
                        }
                    }
                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(isLoading = false, isSuccess = true)
                        }
                    }
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = result.message
                            )
                        }
                    }
                }
            }.launchIn(viewModelScope)
    }
}