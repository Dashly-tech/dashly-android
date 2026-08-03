package com.alizadeturkan.dashly.presentation.auth

/**
 * Register nəticəsi. Backend inteqrasiyası hazır olanda
 * Success içinə lazım olan datanı (userId, token və s.) əlavə et.
 */
sealed interface RegisterResult {
    data class Success(val userId: String) : RegisterResult
    data class Error(val message: String) : RegisterResult
}

/**
 * Bu, YALNIZ contract-dır. Real implementasiya (Retrofit / Firebase / DummyJSON,
 * Dashly-də nə istifadə olunursa) ayrıca `AuthRepositoryImpl`-də yazılmalıdır.
 */
interface AuthRepository {
    suspend fun register(name: String, email: String, password: String): RegisterResult
}