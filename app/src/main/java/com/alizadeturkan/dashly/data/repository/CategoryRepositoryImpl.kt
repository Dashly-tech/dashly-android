package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toDomain
import com.alizadeturkan.dashly.data.remote.service.CategoryApiService
import com.alizadeturkan.dashly.domain.model.CategoryUiModel
import com.alizadeturkan.dashly.domain.repository.CategoryRepository
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryApiService: CategoryApiService
) : CategoryRepository {
    override suspend fun getCategories(): Resource<List<CategoryUiModel>> {
        return try {
            val categoryListDto = categoryApiService.getCategories()
            val categoryList = categoryListDto.map { it.toDomain() }
            Resource.Success(categoryList)
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error("Network error: ${e.localizedMessage ?: "Unknown error"}", e)
        }
    }
}
