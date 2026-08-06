package com.alizadeturkan.dashly.data.remote.service

import com.alizadeturkan.dashly.data.remote.dto.RestaurantDto
import retrofit2.http.GET
import retrofit2.http.Path

interface RestaurantApiService {
    @GET("api/restaurants")
    suspend fun getRestaurants(): List<RestaurantDto>

    @GET("api/restaurants/{id}")
    suspend fun getRestaurantById(
        @Path("id") id: Int
    ): RestaurantDto
}