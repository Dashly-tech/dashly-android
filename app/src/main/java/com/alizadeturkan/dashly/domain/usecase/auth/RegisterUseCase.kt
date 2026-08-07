package com.alizadeturkan.dashly.domain.usecase.auth

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(name: String, email: String, password: String): Flow<Resource<Unit>> {
        return repository.register(name, email, password)
    }
}