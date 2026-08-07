package com.alizadeturkan.dashly.domain.usecase.auth

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(email: String, password: String): Flow<Resource<Unit>> {
        return repository.login(email, password)
    }
}