package com.alizadeturkan.dashly.data.remote.service

import com.alizadeturkan.dashly.data.remote.dto.MenuItemDto
import retrofit2.http.GET
import retrofit2.http.Path

interface MenuApiService {
    @GET("api/menu/{id}")
    suspend fun getMenuById(
        @Path("id") restaurantId: Int
    ): List<MenuItemDto>

}