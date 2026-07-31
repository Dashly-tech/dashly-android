package com.alizadeturkan.dashly.presentation.auth.register

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RegisterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String){
        _uiState.update { it.copy(name = name, errorMessage = null) }
    }

    fun onEmailChange(email: String){
        _uiState.update { it.copy(email = email, errorMessage = null) }
    }

    fun onPasswordChange(password: String){
        _uiState.update { it.copy(password = password, errorMessage = null) }
    }

    fun onRegisterClick(onSuccess: ()-> Unit){}
}