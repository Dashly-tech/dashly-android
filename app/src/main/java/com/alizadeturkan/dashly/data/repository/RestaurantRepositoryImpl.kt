package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toRestaurantUiModel
import com.alizadeturkan.dashly.data.remote.service.RestaurantApiService
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel
import com.alizadeturkan.dashly.domain.repository.RestaurantRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class RestaurantRepositoryImpl @Inject constructor(
    private val restaurantApiService: RestaurantApiService
) : RestaurantRepository {
    override suspend fun getRestaurants(): Resource<List<RestaurantItemUiModel>> {
        return try {
            val restaurantListDto = restaurantApiService.getRestaurants()
            val restaurantList = restaurantListDto.map { it.toRestaurantUiModel() }
            Resource.Success(restaurantList)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(message = "Server error: ${e.localizedMessage}", exception = e)
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }

    override suspend fun getRestaurantById(id: Int): Resource<RestaurantItemUiModel> {
        return try {
            val restaurantDto = restaurantApiService.getRestaurantById(id)
            val restaurant = restaurantDto.toRestaurantUiModel()
            Resource.Success(restaurant)
        } catch (e: IOException) {
            Resource.Error(
                message = "Please check your internet connection.",
                exception = e
            )
        } catch (e: HttpException) {
            Resource.Error(message = "Server error: ${e.localizedMessage}", exception = e)
        } catch (e: Exception) {
            Resource.Error(
                message = "Unexpected error: ${e.localizedMessage}",
                exception = e
            )
        }
    }
}