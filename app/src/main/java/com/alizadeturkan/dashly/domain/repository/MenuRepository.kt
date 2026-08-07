package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel

interface MenuRepository {
    suspend fun getMenuById(restaurantId: Int): Resource<List<MenuItemUiModel>>
}