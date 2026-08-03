package com.alizadeturkan.dashly.presentation.auth

import kotlinx.coroutines.delay
import javax.inject.Inject

/**
 * ⚠️ BU FAKE IMPLEMENTASIYADIR — real backend çağırışı yoxdur.
 *
 * Yalnız kodun compile olması və axının necə işlədiyini görmək üçündür.
 * Real versiyada bura Retrofit ApiService (və ya Firebase Auth) inject
 * olunmalı, `register` funksiyası real network call etməlidir:
 *
 * class AuthRepositoryImpl @Inject constructor(
 *     private val api: AuthApiService
 * ) : AuthRepository {
 *     override suspend fun register(...): RegisterResult {
 *         return try {
 *             val response = api.register(RegisterRequest(name, email, password))
 *             RegisterResult.Success(response.userId)
 *         } catch (e: HttpException) {
 *             RegisterResult.Error(e.message ?: "Server error")
 *         } catch (e: IOException) {
 *             RegisterResult.Error("Network error")
 *         }
 *     }
 * }
 */
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    override suspend fun register(name: String, email: String, password: String): RegisterResult {
        delay(1000) // real network gecikməsini simulyasiya edir
        // TODO: Bunu real API çağırışı ilə əvəz et.
        return if (email.contains("@")) {
            RegisterResult.Success(userId = "fake-user-id")
        } else {
            RegisterResult.Error("Bu email artıq istifadə olunur") // fake error nümunəsi
        }
    }
}