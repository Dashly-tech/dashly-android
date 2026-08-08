package com.alizadeturkan.dashly.presentation.profile

import com.alizadeturkan.dashly.domain.model.UserUiModel

data class ProfileUiState(
    val user: UserUiModel? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)