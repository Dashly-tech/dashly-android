package com.alizadeturkan.dashly.presentation.profile

import com.alizadeturkan.dashly.domain.User

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val error: String? = null,

    val sessionExpired: Boolean = false
)