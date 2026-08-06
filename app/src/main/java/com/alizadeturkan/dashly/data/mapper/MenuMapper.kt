package com.alizadeturkan.dashly.data.mapper

import com.alizadeturkan.dashly.data.remote.dto.MenuItemDto
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel

fun MenuItemDto.toMenuUiModel(): MenuItemUiModel{
    return MenuItemUiModel(
        id = id?.toString().orEmpty(),
        title = name.orEmpty(),
        description = description.orEmpty(),
        price = price?.let { "$$it" } ?: "$0.00",
        imageUrl = imageUrl.orEmpty()
    )
}