package com.alizadeturkan.dashly.data.remote.dto.cart

import com.google.gson.annotations.SerializedName

data class CartResponseDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("restaurant_id") val restaurantId: Int?,
    @SerializedName("items") val items: List<CartItemDto>?,
    @SerializedName("total") val total: Double?
)