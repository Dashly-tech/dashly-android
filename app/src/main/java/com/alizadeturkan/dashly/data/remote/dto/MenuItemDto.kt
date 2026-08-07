package com.alizadeturkan.dashly.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MenuItemDto(
    @SerializedName("id")
    val id: Int?,
    @SerializedName("restaurant_id")
    val restaurantId: Int?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("price")
    val price: Double?,
    @SerializedName("image_url")
    val imageUrl: String?,
    @SerializedName("category")
    val category: String?,
    @SerializedName("is_available")
    val isAvailable: Boolean?
)
