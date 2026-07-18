package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.CategoryDto
import com.alizadeturkan.dashly.domain.Category

fun CategoryDto.toDomain(): Category {
    return Category(
        id = id ?: 0,
        name = name ?: "Unknown",
        icon = icon ?: "🍔"
    )
}