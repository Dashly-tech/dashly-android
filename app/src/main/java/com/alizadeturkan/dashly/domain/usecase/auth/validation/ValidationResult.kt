package com.alizadeturkan.dashly.domain.usecase.auth.validation

data class ValidationResult(
    val successful: Boolean,
    val errorMessage: String? = null
)
