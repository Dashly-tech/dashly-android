package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.remote.dto.user.UserResponseDto

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun register(
        name: String,
        email: String,
        password: String
    ): Flow<Resource<Unit>>

    fun login(email: String, password: String): Flow<Resource<Unit>>
    suspend fun getProfile(): Resource<UserResponseDto>//flow
    suspend fun logout(): Resource<Unit>//flow
}