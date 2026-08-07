package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.User

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun register(name: String, email: String, password: String): Resource<User>
    suspend fun login(email: String, password: String): Resource<User>
    suspend fun getProfile(): Resource<User>
    suspend fun logout(): Resource<Unit>
}