package com.alizadeturkan.dashly.presentation.cart

import com.alizadeturkan.dashly.domain.CartItem

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val total: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val isEmpty: Boolean
        get() = items.isEmpty() && !isLoading
}