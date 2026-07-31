package com.alizadeturkan.dashly.presentation.catalog

import com.alizadeturkan.dashly.domain.Category

data class CategoryUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
