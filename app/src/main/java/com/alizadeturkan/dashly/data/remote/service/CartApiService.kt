package com.alizadeturkan.dashly.data.remote.service

import com.alizadeturkan.dashly.data.remote.dto.cart.AddCartItemRequest
import com.alizadeturkan.dashly.data.remote.dto.cart.CartResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface CartApiService {

    @GET("api/cart")
    suspend fun getCart(): CartResponseDto

    @POST("api/cart/items")
    suspend fun addItem(@Body request: AddCartItemRequest): CartResponseDto

    @PATCH("api/cart/items/{itemId}/increment")
    suspend fun incrementItem(@Path("itemId") itemId: Int): CartResponseDto

    @PATCH("api/cart/items/{itemId}/decrement")
    suspend fun decrementItem(@Path("itemId") itemId: Int): CartResponseDto

    @DELETE("api/cart/items/{itemId}")
    suspend fun removeItem(@Path("itemId") itemId: Int): CartResponseDto

    @DELETE("api/cart")
    suspend fun clearCart(): Response<Unit>
}