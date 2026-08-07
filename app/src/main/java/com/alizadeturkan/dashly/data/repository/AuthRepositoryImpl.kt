package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.core.network.PersistentCookieJar
import com.alizadeturkan.dashly.data.remote.AuthApiService
import com.alizadeturkan.dashly.data.remote.ErrorResponseDto
import com.alizadeturkan.dashly.data.remote.LoginRequest
import com.alizadeturkan.dashly.data.remote.RegisterRequest
import com.alizadeturkan.dashly.data.remote.toDomain
import com.alizadeturkan.dashly.domain.User
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import com.google.gson.Gson
import javax.inject.Inject


class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
    private val cookieJar: PersistentCookieJar
) : AuthRepository {

    private val gson = Gson()

    override suspend fun register(name: String, email: String, password: String): Resource<User> {
        return try {
            val response = api.register(RegisterRequest(name, email, password))
            val userDto = response.user
                ?: return Resource.Error("Server cavabında istifadəçi məlumatı yoxdur")
            Resource.Success(userDto.toDomain())
        } catch (e: retrofit2.HttpException) {
            Resource.Error(parseHttpError(e), e)
        } catch (e: java.io.IOException) {
            Resource.Error("İnternet bağlantısını yoxlayın", e)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Naməlum xəta", e)
        }
    }

    override suspend fun login(email: String, password: String): Resource<User> {
        return try {
            val response = api.login(LoginRequest(email, password))
            val userDto = response.user
                ?: return Resource.Error("Server cavabında istifadəçi məlumatı yoxdur")
            Resource.Success(userDto.toDomain())
        } catch (e: retrofit2.HttpException) {
            Resource.Error(parseHttpError(e), e)
        } catch (e: java.io.IOException) {
            Resource.Error("İnternet bağlantısını yoxlayın", e)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Naməlum xəta", e)
        }
    }

    override suspend fun getProfile(): Resource<User> {
        return try {
            val response = api.getProfile()
            val userDto = response.user
                ?: return Resource.Error("Server cavabında istifadəçi məlumatı yoxdur")
            Resource.Success(userDto.toDomain())
        } catch (e: retrofit2.HttpException) {

            Resource.Error(parseHttpError(e), e)
        } catch (e: java.io.IOException) {
            Resource.Error("İnternet bağlantısını yoxlayın", e)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Naməlum xəta", e)
        }
    }

    override suspend fun logout(): Resource<Unit> {
        return try {
            val response = api.logout()

            cookieJar.clear()
            if (response.isSuccessful) {
                Resource.Success(Unit)
            } else {
                Resource.Error("Çıxış edilmədi (${response.code()})")
            }
        } catch (e: Exception) {

            cookieJar.clear()
            Resource.Error(e.localizedMessage ?: "Çıxış zamanı xəta, lokal olaraq çıxıldı", e)
        }
    }

    private fun parseHttpError(e: retrofit2.HttpException): String {
        val realMessage = try {
            val errorBody = e.response()?.errorBody()?.string()
            if (errorBody.isNullOrBlank()) null
            else gson.fromJson(errorBody, ErrorResponseDto::class.java)?.message
        } catch (parseException: Exception) {
            null
        }
        return realMessage ?: genericMessage(e.code())
    }

    private fun genericMessage(code: Int): String = when (code) {
        400 -> "Məlumatlar düzgün deyil"
        401 -> "Email və ya şifrə yanlışdır"
        409 -> "Bu email artıq istifadə olunur"
        else -> "Server xətası ($code)"
    }
}