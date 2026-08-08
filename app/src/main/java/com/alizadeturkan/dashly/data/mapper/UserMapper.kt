package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.dto.user.UserDto
import com.alizadeturkan.dashly.data.remote.dto.user.UserResponseDto
import com.alizadeturkan.dashly.domain.model.UserUiModel

fun UserDto.toUserUiModel(): UserUiModel {
    return UserUiModel(
        id = id ?: 0,
        name = name,
        email = email,
        role = role,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun UserResponseDto.toUserUiModel(): UserUiModel {
    return user.toUserUiModel()
}