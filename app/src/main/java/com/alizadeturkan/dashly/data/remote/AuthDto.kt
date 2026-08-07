package com.alizadeturkan.dashly.data.remote

import com.alizadeturkan.dashly.domain.User
import com.google.gson.annotations.SerializedName

/**
 * DİQQƏT: `password_hash` xaric hər şey `safeUser` kimi qayıdır (auth.controller.ts,
 * profile funksiyası), amma `user`-in TAM sahə siyahısını (User model/DB schema)
 * görməmişəm. Bu DTO ağlabatan, ehtimal olunan sahələri ehtiva edir — hamısı
 * nullable, ona görə səhv addan asılı olmayaraq crash olmayacaq, sadəcə həmin
 * sahə `null` qalacaq. Dəqiqləşdirmək üçün: backend-dəki User model/migration
 * faylını göndər, mən bunu tam dəqiqləşdirərəm.
 */
data class UserDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("email") val email: String?,
    @SerializedName("role") val role: String?
)

data class AuthResponseDto(
    @SerializedName("user") val user: UserDto?
)


data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)


data class RegisterRequest(
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class ErrorResponseDto(
    @SerializedName("message") val message: String?
)

fun UserDto.toDomain(): User {
    return User(
        id = id ?: 0,
        name = name,
        email = email,
        role = role
    )
}