package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.Category

interface CategoryRepository {
    suspend fun getCategories(): Resource<List<Category>>
}