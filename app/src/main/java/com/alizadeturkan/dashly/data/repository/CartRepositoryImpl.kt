package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.remote.AddCartItemRequest
import com.alizadeturkan.dashly.data.remote.CartApiService
import com.alizadeturkan.dashly.data.remote.toDomain
import com.alizadeturkan.dashly.domain.Cart
import com.alizadeturkan.dashly.domain.repository.CartRepository
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val api: CartApiService
) : CartRepository {

    override suspend fun getCart(): Resource<Cart> = try {
        Resource.Success(api.getCart().toDomain())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Səbət yüklənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun addItem(menuItemId: Int): Resource<Cart> = try {
        Resource.Success(api.addItem(AddCartItemRequest(menuItemId)).toDomain())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Məhsul əlavə olunmadı: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun incrementItem(cartItemId: Int): Resource<Cart> = try {
        Resource.Success(api.incrementItem(cartItemId).toDomain())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Yenilənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun decrementItem(cartItemId: Int): Resource<Cart> = try {
        Resource.Success(api.decrementItem(cartItemId).toDomain())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Yenilənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun removeItem(cartItemId: Int): Resource<Cart> = try {
        Resource.Success(api.removeItem(cartItemId).toDomain())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Silinmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun clearCart(): Resource<Unit> = try {
        val response = api.clearCart()
        if (response.isSuccessful) {
            Resource.Success(Unit)
        } else {
            Resource.Error("Səbət təmizlənmədi (${response.code()})")
        }
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Səbət təmizlənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }
}