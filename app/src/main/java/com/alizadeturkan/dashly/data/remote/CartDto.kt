package com.alizadeturkan.dashly.data.remote

import com.alizadeturkan.dashly.domain.Cart
import com.alizadeturkan.dashly.domain.CartItem
import com.google.gson.annotations.SerializedName

data class CartDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("restaurant_id") val restaurantId: Int?,
    @SerializedName("items") val items: List<CartItemDto>?,
    @SerializedName("total") val total: Double?
)

data class CartItemDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("menu_item_id") val menuItemId: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("price") val price: Double?,
    @SerializedName("image") val image: String?,
    @SerializedName("quantity") val quantity: Int?,
    @SerializedName("subtotal") val subtotal: Double?
)

data class AddCartItemRequest(
    @SerializedName("menu_item_id") val menuItemId: Int
)

fun CartDto.toDomain(): Cart {
    return Cart(
        id = id ?: 0,
        restaurantId = restaurantId,
        items = items.orEmpty().mapNotNull { it.toDomainOrNull() },
        total = total ?: 0.0
    )
}

private fun CartItemDto.toDomainOrNull(): CartItem? {
    val itemId = id ?: return null
    return CartItem(
        id = itemId,
        menuItemId = menuItemId ?: return null,
        name = name ?: "Naməlum məhsul",
        price = price ?: 0.0,
        image = image,
        quantity = quantity ?: 1,
        subtotal = subtotal ?: 0.0
    )
}