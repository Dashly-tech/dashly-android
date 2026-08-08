package com.alizadeturkan.dashly.presentation.cart

import com.alizadeturkan.dashly.domain.model.CartItemUiModel

data class CartUiState(
    val items: List<CartItemUiModel> = emptyList(),
    val total: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val isEmpty: Boolean
        get() = items.isEmpty() && !isLoading
}