package com.alizadeturkan.dashly.domain.model

data class CartUiModel(
    val id: Int,
    val restaurantId: Int,
    val items: List<CartItemUiModel>,
    val total: Double
)