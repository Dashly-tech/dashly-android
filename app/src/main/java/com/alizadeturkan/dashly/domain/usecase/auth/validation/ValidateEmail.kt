package com.alizadeturkan.dashly.domain.usecase.auth.validation

import android.util.Patterns
import javax.inject.Inject

class ValidateEmail @Inject constructor() {
    operator fun invoke(email: String): ValidationResult {
        if (email.isBlank()) {
            return ValidationResult(successful = false, errorMessage = "Email cannot be empty")
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return ValidationResult(successful = false, errorMessage = "Please enter a valid email address")
        }
        return ValidationResult(successful = true)
    }
}