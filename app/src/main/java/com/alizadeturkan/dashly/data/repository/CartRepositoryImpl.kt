package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toCartUiModel
import com.alizadeturkan.dashly.data.remote.dto.cart.AddCartItemRequest
import com.alizadeturkan.dashly.data.remote.service.CartApiService
import com.alizadeturkan.dashly.domain.model.CartUiModel
import com.alizadeturkan.dashly.domain.repository.CartRepository
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val api: CartApiService
) : CartRepository {

    override suspend fun getCart(): Resource<CartUiModel> = try {
        Resource.Success(api.getCart().toCartUiModel())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Səbət yüklənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun addItem(menuItemId: Int): Resource<CartUiModel> = try {
        Resource.Success(api.addItem(AddCartItemRequest(menuItemId)).toCartUiModel())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Məhsul əlavə olunmadı: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun incrementItem(cartItemId: Int): Resource<CartUiModel> = try {
        Resource.Success(api.incrementItem(cartItemId).toCartUiModel())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Yenilənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun decrementItem(cartItemId: Int): Resource<CartUiModel> = try {
        Resource.Success(api.decrementItem(cartItemId).toCartUiModel())
    } catch (e: Exception) {
        e.printStackTrace()
        Resource.Error("Yenilənmədi: ${e.localizedMessage ?: "Naməlum xəta"}", e)
    }

    override suspend fun removeItem(cartItemId: Int): Resource<CartUiModel> = try {
        Resource.Success(api.removeItem(cartItemId).toCartUiModel())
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