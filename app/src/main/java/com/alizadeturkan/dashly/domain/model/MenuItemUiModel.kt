package com.alizadeturkan.dashly.domain.model

data class MenuItemUiModel(
    val id: String,
    val title: String,
    val restaurantName: String,
    val location: String,
    val price: String,
    val imageUrl: String
)