package com.alizadeturkan.dashly.presentation.menu

import com.alizadeturkan.dashly.domain.model.MenuItemUiModel
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel

data class MenuUiState(
    val restaurant: RestaurantItemUiModel? = null,
    val menuItems: List<MenuItemUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
