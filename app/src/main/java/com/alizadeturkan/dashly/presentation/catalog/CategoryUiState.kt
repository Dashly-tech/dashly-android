package com.alizadeturkan.dashly.presentation.catalog

import com.alizadeturkan.dashly.domain.model.CategoryUiModel

data class CategoryUiState(
    val categories: List<CategoryUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
