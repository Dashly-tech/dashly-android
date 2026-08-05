package com.alizadeturkan.dashly.domain.usecase.auth.validation

import javax.inject.Inject

class ValidateName @Inject constructor() {
    operator fun invoke(name: String): ValidationResult {
        if (name.isBlank()) {
            return ValidationResult(successful = false, errorMessage = "Name cannot be empty")
        }
        if (name.trim().length < 3) {
            return ValidationResult(successful = false, errorMessage = "Name must be at least 3 characters")
        }
        return ValidationResult(successful = true)
    }
}