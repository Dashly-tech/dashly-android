package com.alizadeturkan.dashly.presentation.auth.register

sealed interface RegisterUiEvent {
    data class NameChanged(val name: String) : RegisterUiEvent
    data class EmailChanged(val email: String) : RegisterUiEvent
    data class PasswordChanged(val password: String) : RegisterUiEvent
    data object RegisterClicked : RegisterUiEvent
    data object ErrorDismissed : RegisterUiEvent
}