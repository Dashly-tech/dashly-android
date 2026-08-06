package com.alizadeturkan.dashly.domain.usecase.menu

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel
import com.alizadeturkan.dashly.domain.repository.MenuRepository
import javax.inject.Inject

class GetMenuByRestaurantId @Inject constructor(
    private val menuRepository: MenuRepository
) {
    suspend operator fun invoke(restaurantId:Int): Resource<List<MenuItemUiModel>>{
        return menuRepository.getMenuById(restaurantId)
    }
}