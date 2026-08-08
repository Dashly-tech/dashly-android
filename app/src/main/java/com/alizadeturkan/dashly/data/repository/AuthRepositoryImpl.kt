package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.local.TokenManager
import com.alizadeturkan.dashly.data.mapper.toUserUiModel
import com.alizadeturkan.dashly.data.remote.dto.authDto.AuthResponseDto
import com.alizadeturkan.dashly.data.remote.dto.authDto.LoginRequestDto
import com.alizadeturkan.dashly.data.remote.dto.authDto.RegisterRequestDto
import com.alizadeturkan.dashly.data.remote.dto.user.UserResponseDto
import com.alizadeturkan.dashly.data.remote.service.AuthApiService
import com.alizadeturkan.dashly.domain.model.UserUiModel
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import okhttp3.ResponseBody
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
    private val tokenManager: TokenManager,
    private val gson: Gson,
) : AuthRepository {

    override val isLoggedIn: Flow<Boolean> = tokenManager.accessToken.map { token ->
        !token.isNullOrEmpty()
    }

    override fun register(name: String, email: String, password: String): Flow<Resource<Unit>> =
        flow {
            emit(Resource.Loading)
            try {
                val response = api.register(RegisterRequestDto(name, email, password))
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.accessToken != null && body.refreshToken != null) {
                        tokenManager.saveTokens(body.accessToken, body.refreshToken)
                    }
                    emit(Resource.Success(Unit))
                } else {
                    val errorMsg = parseError(response.errorBody())
                    emit(Resource.Error(message = errorMsg))
                }
            } catch (e: IOException) {
                emit(
                    Resource.Error(
                        message = "Please check your internet connection.",
                        exception = e
                    )
                )
            } catch (e: HttpException) {
                emit(Resource.Error(message = "Server error: ${e.localizedMessage}", exception = e))
            } catch (e: Exception) {
                emit(
                    Resource.Error(
                        message = "Unexpected error: ${e.localizedMessage}",
                        exception = e
                    )
                )
            }
        }

    override fun login(
        email: String,
        password: String
    ): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading)
        try {
            val response = api.login(LoginRequestDto(email, password))
            if (response.isSuccessful) {
                val body = response.body()
                val accessToken = body?.accessToken
                val refreshToken = body?.refreshToken

                if (!accessToken.isNullOrEmpty() && !refreshToken.isNullOrEmpty()) {
                    tokenManager.saveTokens(
                        accessToken, refreshToken
                    )
                    emit(Resource.Success(Unit))
                } else if (!accessToken.isNullOrEmpty()) {
                    tokenManager.saveTokens(
                        accessToken = accessToken,
                        refreshToken = ""
                    )
                    emit(Resource.Success(Unit))
                } else {
                    emit(Resource.Error("Token is missing from server response."))
                }
            } else {
                val errorMsg = parseError(response.errorBody())
                emit(Resource.Error(errorMsg))
            }
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected HTTP error occurred."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unknown error occurred."))
        }
    }

    override fun getProfile(): Flow<Resource<UserUiModel>> = flow {
        emit(Resource.Loading)
        try {
            val response = api.getProfile()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    val uiModel = body.toUserUiModel()
                    emit(Resource.Success(uiModel))
                } else {
                    emit(Resource.Error("User not found."))
                }
            } else {
                val errorMsg = parseError(response.errorBody())
                emit(Resource.Error(errorMsg))
            }
        } catch (e: IOException) {
            emit(
                Resource.Error(
                    message = "Please check your internet connection.",
                    exception = e
                )
            )
        } catch (e: HttpException) {
            emit(Resource.Error(message = "Server error: ${e.localizedMessage}", exception = e))
        } catch (e: Exception) {
            emit(
                Resource.Error(
                    message = "Unexpected error: ${e.localizedMessage}",
                    exception = e
                )
            )
        }
    }

    override fun logout(): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading)
        try {
            val response = api.logout()

            tokenManager.clearTokens()

            if (response.isSuccessful) {
                emit(Resource.Success(Unit))
            } else {
                val errorMsg = parseError(response.errorBody())
                emit(Resource.Error(errorMsg))
            }
        } catch (e: Exception) {
            tokenManager.clearTokens()
            emit(Resource.Success(Unit))
        }
    }

    private fun parseError(errorBody: ResponseBody?): String {
        return try {
            val errorJson = errorBody?.string()
            val response = gson.fromJson(errorJson, AuthResponseDto::class.java)
            response.message ?: "An unexpected error occurred."
        } catch (e: Exception) {
            "An error occurred."
        }
    }
}