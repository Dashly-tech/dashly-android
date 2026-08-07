package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toCategoryUiModel
import com.alizadeturkan.dashly.data.remote.service.CategoryApiService
import com.alizadeturkan.dashly.domain.model.CategoryUiModel
import com.alizadeturkan.dashly.domain.repository.CategoryRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryApiService: CategoryApiService
) : CategoryRepository {
    override suspend fun getCategories(): Resource<List<CategoryUiModel>> {
        return try {
            val categoryListDto = categoryApiService.getCategories()
            val categoryList = categoryListDto.map { it.toCategoryUiModel() }
            Resource.Success(categoryList)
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
