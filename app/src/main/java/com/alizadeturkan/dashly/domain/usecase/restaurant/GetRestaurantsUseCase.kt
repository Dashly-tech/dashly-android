package com.alizadeturkan.dashly.domain.usecase.restaurant

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel
import com.alizadeturkan.dashly.domain.repository.RestaurantRepository
import javax.inject.Inject

class GetRestaurantsUseCase @Inject constructor(
    private val restaurantRepository: RestaurantRepository
) {
    suspend operator fun invoke(): Resource<List<RestaurantItemUiModel>> {
        return restaurantRepository.getRestaurants()
    }
}