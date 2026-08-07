package com.alizadeturkan.dashly.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * Path-lər `cart.routes.ts`-ə əsaslanır. Mount path (`/api/cart`) fərz edilib —
 * digər resurslarla (categories, restaurants, users, auth) eyni naming pattern-i
 * izləyir, amma `app.ts`/`server.ts`-də təsdiqlə.
 *
 * DİQQƏT: bütün endpoint-lər `authMiddleware` tələb edir. Bu, `NetworkModule`-un
 * `OkHttpClient`-ində bir Authorization-header-əlavə edən interceptor olmasını
 * tələb edir — hazırda bu, mövcud deyil (AuthRepositoryImpl hələ fake, token
 * saxlamır). Bu interceptor əlavə olunmayınca, bu sorğuların hamısı 401 qaytaracaq.
 */
interface CartApiService {

    @GET("api/cart")
    suspend fun getCart(): CartDto

    @POST("api/cart/items")
    suspend fun addItem(@Body request: AddCartItemRequest): CartDto

    @PATCH("api/cart/items/{itemId}/increment")
    suspend fun incrementItem(@Path("itemId") itemId: Int): CartDto

    @PATCH("api/cart/items/{itemId}/decrement")
    suspend fun decrementItem(@Path("itemId") itemId: Int): CartDto

    @DELETE("api/cart/items/{itemId}")
    suspend fun removeItem(@Path("itemId") itemId: Int): CartDto

    @DELETE("api/cart")
    suspend fun clearCart(): Response<Unit>
}