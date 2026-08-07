package com.alizadeturkan.dashly.presentation.auth.login

sealed interface LoginUiEvent {
    data class EmailChanged(val email: String) : LoginUiEvent
    data class PasswordChanged(val password: String) : LoginUiEvent
    data object LoginClicked : LoginUiEvent
    data object ErrorDismissed : LoginUiEvent
}
