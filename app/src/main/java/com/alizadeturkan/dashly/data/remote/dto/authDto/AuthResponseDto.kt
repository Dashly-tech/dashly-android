package com.alizadeturkan.dashly.data.remote.dto.authDto

import com.google.gson.annotations.SerializedName

data class AuthResponseDto(
    @SerializedName("accessToken") val accessToken: String?,
    @SerializedName("refreshToken") val refreshToken: String?,
    @SerializedName("message") val message: String?
)
