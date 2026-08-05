package com.alizadeturkan.dashly.domain.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.CategoryUiModel

interface CategoryRepository {
    suspend fun getCategories(): Resource<List<CategoryUiModel>>
}