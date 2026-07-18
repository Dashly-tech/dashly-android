package com.alizadeturkan.dashly.presentation.category

import com.alizadeturkan.dashly.domain.Category

data class CategoryUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
