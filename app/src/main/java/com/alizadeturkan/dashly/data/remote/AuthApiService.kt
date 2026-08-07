package com.alizadeturkan.dashly.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Mount path (`/api/auth`) digər resurslarla eyni pattern-ə əsasən fərz edilib
 * (categories/restaurants/users kimi). Token bu endpoint-lərin CAVABINDA yoxdur —
 * server `Set-Cookie: token=...` göndərir, PersistentCookieJar onu tutub
 * sonrakı sorğulara avtomatik əlavə edir. Bu interfeys yalnız `user` datasını
 * emal edir, token-lə heç maraqlanmır.
 */
interface AuthApiService {

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponseDto

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponseDto

    @POST("api/auth/logout")
    suspend fun logout(): Response<Unit>

    @GET("api/auth/profile")
    suspend fun getProfile(): AuthResponseDto
}