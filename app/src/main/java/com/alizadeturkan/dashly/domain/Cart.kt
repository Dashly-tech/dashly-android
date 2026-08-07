package com.alizadeturkan.dashly.domain

data class Cart(
    val id: Int,
    val restaurantId: Int?,
    val items: List<CartItem>,
    val total: Double
)
