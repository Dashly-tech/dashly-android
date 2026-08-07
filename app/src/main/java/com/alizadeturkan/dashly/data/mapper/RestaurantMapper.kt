package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.dto.RestaurantDto
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel

fun RestaurantDto.toRestaurantUiModel(): RestaurantItemUiModel {
    return RestaurantItemUiModel(
        id = id.toString(),
        name = name.orEmpty(),
        type = cuisineType.orEmpty(),
        location = address ?: locationText.orEmpty(),
        phoneNumber = whatsappNumber.orEmpty(),
        imageUrl = coverImage ?: logo.orEmpty()
    )
}