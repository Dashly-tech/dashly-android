package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.Cart

interface CartRepository {
    suspend fun getCart(): Resource<Cart>
    suspend fun addItem(menuItemId: Int): Resource<Cart>
    suspend fun incrementItem(cartItemId: Int): Resource<Cart>
    suspend fun decrementItem(cartItemId: Int): Resource<Cart>
    suspend fun removeItem(cartItemId: Int): Resource<Cart>
    suspend fun clearCart(): Resource<Unit>
}