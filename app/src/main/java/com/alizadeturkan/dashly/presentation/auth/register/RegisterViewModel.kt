package com.alizadeturkan.dashly.presentation.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.usecase.auth.RegisterUseCase
import com.alizadeturkan.dashly.domain.usecase.auth.validation.ValidateEmail
import com.alizadeturkan.dashly.domain.usecase.auth.validation.ValidateName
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
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val validateName: ValidateName,
    private val validateEmail: ValidateEmail,
    private val validatePassword: ValidatePassword
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onEvent(event: RegisterUiEvent) {
        when (event) {
            is RegisterUiEvent.NameChanged -> {
                _uiState.update { it.copy(name = event.name) }
            }

            is RegisterUiEvent.EmailChanged -> {
                _uiState.update { it.copy(email = event.email) }
            }

            is RegisterUiEvent.PasswordChanged -> {
                _uiState.update { it.copy(password = event.password) }
            }

            is RegisterUiEvent.RegisterClicked -> {
                submitData()
            }

            is RegisterUiEvent.ErrorDismissed -> {
                _uiState.update { it.copy(errorMessage = null) }
            }
        }
    }

    private fun submitData() {
        val currentState = _uiState.value

        val nameResult = validateName(currentState.name)
        val emailResult = validateEmail(currentState.email)
        val passwordResult = validatePassword(currentState.password)

        val hasError = listOf(nameResult, emailResult, passwordResult).any { !it.successful }

        if (hasError) {
            _uiState.update {
                it.copy(
                    nameError = nameResult.errorMessage,
                    emailError = emailResult.errorMessage,
                    passwordError = passwordResult.errorMessage
                )
            }
            return
        }
        registerUseCase(currentState.name, currentState.email, currentState.password)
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