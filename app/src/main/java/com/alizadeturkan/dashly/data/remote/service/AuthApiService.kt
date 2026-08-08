package com.alizadeturkan.dashly.data.remote.service

import com.alizadeturkan.dashly.data.remote.dto.authDto.RegisterRequestDto
import com.alizadeturkan.dashly.data.remote.dto.authDto.AuthResponseDto
import com.alizadeturkan.dashly.data.remote.dto.authDto.LoginRequestDto
import com.alizadeturkan.dashly.data.remote.dto.user.UserResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/auth/register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): Response<AuthResponseDto>

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<AuthResponseDto>

    //

    @POST("api/auth/logout")
    suspend fun logout(): Response<Unit>

    @GET("api/auth/profile")
    suspend fun getProfile(): Response<UserResponseDto>
}