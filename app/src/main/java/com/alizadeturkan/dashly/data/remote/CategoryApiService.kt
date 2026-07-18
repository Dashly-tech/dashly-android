package com.alizadeturkan.dashly.data.remote

import com.alizadeturkan.dashly.core.data.Resource
import retrofit2.Response
import retrofit2.http.GET

interface CategoryApiService {
    @GET("api/categories")
    suspend fun getCategories(): List<CategoryDto>
}