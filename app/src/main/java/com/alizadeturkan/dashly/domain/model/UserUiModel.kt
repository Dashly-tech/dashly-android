package com.alizadeturkan.dashly.domain.model

data class UserUiModel(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val isActive: Boolean,
    val createdAt: String,
    val updatedAt: String
)
