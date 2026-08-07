package com.alizadeturkan.dashly.data.remote.service

import com.alizadeturkan.dashly.data.remote.dto.CategoryDto
import retrofit2.http.GET

interface CategoryApiService {
    @GET("api/categories")
    suspend fun getCategories(): List<CategoryDto>
}