package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.dto.CategoryDto
import com.alizadeturkan.dashly.domain.model.CategoryUiModel

fun CategoryDto.toCategoryUiModel(): CategoryUiModel {
    return CategoryUiModel(
        id = id ?: 0,
        name = name ?: "Unknown",
        icon = icon ?: "🍔"
    )
}