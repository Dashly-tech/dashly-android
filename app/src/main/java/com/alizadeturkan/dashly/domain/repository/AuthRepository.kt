package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun register(
        name: String,
        email: String,
        password: String
    ): Flow<Resource<Unit>>

 fun login(email: String, password: String): Flow<Resource<Unit>>
// fun logout(): Flow<Resource<Unit>>
}