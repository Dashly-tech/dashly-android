package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.dto.cart.CartItemDto
import com.alizadeturkan.dashly.data.remote.dto.cart.CartResponseDto
import com.alizadeturkan.dashly.domain.model.CartItemUiModel
import com.alizadeturkan.dashly.domain.model.CartUiModel

fun CartItemDto.toCartItemUiModel(): CartItemUiModel {
    return CartItemUiModel(
        id = id ?: 0,
        menuItemId = menuItemId ?: 0,
        name = name.orEmpty(),
        price = price ?: 0.0,
        image = image.orEmpty(),
        quantity = quantity ?: 1,
        subtotal = subtotal ?: 0.0
    )
}

fun CartResponseDto.toCartUiModel(): CartUiModel {
    return CartUiModel(
        id = id ?: 0,
        restaurantId = restaurantId ?: 0,
        items = items?.map { it.toCartItemUiModel() } ?: emptyList(),
        total = total ?: 0.0
    )
}