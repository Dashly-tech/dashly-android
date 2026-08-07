package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel

interface RestaurantRepository {
    suspend fun getRestaurants(): Resource<List<RestaurantItemUiModel>>
    suspend fun getRestaurantById(id: Int): Resource<RestaurantItemUiModel>
}