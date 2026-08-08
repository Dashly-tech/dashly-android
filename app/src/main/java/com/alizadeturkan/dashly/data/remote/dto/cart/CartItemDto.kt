package com.alizadeturkan.dashly.data.remote.dto.cart

import com.google.gson.annotations.SerializedName

data class CartItemDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("menu_item_id") val menuItemId: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("price") val price: Double?,
    @SerializedName("image") val image: String?,
    @SerializedName("quantity") val quantity: Int?,
    @SerializedName("subtotal") val subtotal: Double?
)
