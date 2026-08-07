package com.alizadeturkan.dashly.data.repository

import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.data.mapper.toMenuUiModel
import com.alizadeturkan.dashly.data.remote.service.MenuApiService
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel
import com.alizadeturkan.dashly.domain.repository.MenuRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class MenuRepositoryImpl @Inject constructor(
    private val menuApiService: MenuApiService
) : MenuRepository {
    override suspend fun getMenuById(restaurantId: Int): Resource<List<MenuItemUiModel>> {
        return try {
            val menuListDto = menuApiService.getMenuById(restaurantId)
            val menuList = menuListDto.map { it.toMenuUiModel() }
            Resource.Success(menuList)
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