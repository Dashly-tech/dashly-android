package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.CartUiModel

interface CartRepository {
    suspend fun getCart(): Resource<CartUiModel>
    suspend fun addItem(menuItemId: Int): Resource<CartUiModel>
    suspend fun incrementItem(cartItemId: Int): Resource<CartUiModel>
    suspend fun decrementItem(cartItemId: Int): Resource<CartUiModel>
    suspend fun removeItem(cartItemId: Int): Resource<CartUiModel>
    suspend fun clearCart(): Resource<Unit>
}