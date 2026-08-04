package com.alizadeturkan.dashly.domain.model

data class RestaurantUiModel(
    val id: String,
    val name: String,
    val type: String,
    val location: String,
    val phoneNumber: String,
    val imageUrl: String
)
