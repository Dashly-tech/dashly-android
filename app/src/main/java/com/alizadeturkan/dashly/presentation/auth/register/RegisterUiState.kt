package com.alizadeturkan.dashly.presentation.auth.register

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val generalError: String? = null
)
{
    val hasFieldErrors: Boolean
        get() = listOf(
            nameError,
            emailError,
            passwordError,
            confirmPasswordError)
            .any { it != null }
}