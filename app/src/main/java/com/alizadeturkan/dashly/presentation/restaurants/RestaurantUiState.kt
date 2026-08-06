package com.alizadeturkan.dashly.presentation.restaurants

import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel

data class RestaurantUiState(
    val restaurants: List<RestaurantItemUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)