package com.alizadeturkan.dashly.domain.usecase.category

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.model.CategoryUiModel
import com.alizadeturkan.dashly.domain.repository.CategoryRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) {
    suspend operator fun invoke(): Resource<List<CategoryUiModel>> {
        return categoryRepository.getCategories()
    }
}