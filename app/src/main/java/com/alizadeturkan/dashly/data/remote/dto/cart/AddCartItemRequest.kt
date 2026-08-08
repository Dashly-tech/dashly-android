package com.alizadeturkan.dashly.data.remote.dto.cart

import com.google.gson.annotations.SerializedName

data class AddCartItemRequest(
    @SerializedName("menu_item_id") val menuItemId: Int
)
