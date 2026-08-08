package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toCartUiModel
import com.alizadeturkan.dashly.data.remote.dto.cart.AddCartItemRequest
import com.alizadeturkan.dashly.data.remote.service.CartApiService
import com.alizadeturkan.dashly.domain.model.CartUiModel
import com.alizadeturkan.dashly.domain.repository.CartRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val api: CartApiService
) : CartRepository {

    override suspend fun getCart(): Resource<CartUiModel> {
        return try {
            val cartUiModel = api.getCart().toCartUiModel()
            Resource.Success(cartUiModel)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun addItem(menuItemId: Int): Resource<CartUiModel> {
        return try {
            val cartUiModel = api.addItem(AddCartItemRequest(menuItemId)).toCartUiModel()
            Resource.Success(cartUiModel)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun incrementItem(cartItemId: Int): Resource<CartUiModel> {
        return try {
            val cartUiModel = api.incrementItem(cartItemId).toCartUiModel()
            Resource.Success(cartUiModel)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun decrementItem(cartItemId: Int): Resource<CartUiModel> {
        return try {
            val cartUiModel = api.decrementItem(cartItemId).toCartUiModel()
            Resource.Success(cartUiModel)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun removeItem(cartItemId: Int): Resource<CartUiModel> {
        return try {
            val cartUiModel = api.removeItem(cartItemId).toCartUiModel()
            Resource.Success(cartUiModel)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun clearCart(): Resource<Unit> {
        return try {
            val response = api.clearCart()
            if (response.isSuccessful) {
                Resource.Success(Unit)
            } else {
                Resource.Error(message = "Failed to clear cart (${response.code()})")
            }
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(
                message = "Server error: ${e.localizedMessage}",
                exception = e
            )
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }
}
