package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.remote.dto.user.UserResponseDto
import com.alizadeturkan.dashly.domain.model.UserUiModel

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val isLoggedIn: Flow<Boolean>
    fun register(
        name: String,
        email: String,
        password: String
    ): Flow<Resource<Unit>>

    fun login(email: String, password: String): Flow<Resource<Unit>>
    fun getProfile(): Flow<Resource<UserUiModel>>
    fun logout(): Flow<Resource<Unit>>
}