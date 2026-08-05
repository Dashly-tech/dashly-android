package com.alizadeturkan.dashly.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CategoryDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("slug") val slug: String?,
    @SerializedName("icon") val icon: String?,
    @SerializedName("is_active") val isActive: Boolean?
)