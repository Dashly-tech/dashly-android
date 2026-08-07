package com.alizadeturkan.dashly.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RestaurantDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String?,
    @SerializedName("slug")
    val slug: String?,
    @SerializedName("owner_id")
    val ownerId: Int?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("logo")
    val logo: String?,
    @SerializedName("cover_image")
    val coverImage: String?,
    @SerializedName("whatsapp_number")
    val whatsappNumber: String?,
    @SerializedName("address")
    val address: String?,
    @SerializedName("location_text")
    val locationText: String?,
    @SerializedName("cuisine_type")
    val cuisineType: String?,
    @SerializedName("delivery_zone")
    val deliveryZone: String?,
    @SerializedName("is_active")
    val isActive: Boolean?,
    @SerializedName("created_at")
    val createdAt: String?,
    @SerializedName("updated_at")
    val updatedAt: String?
)
