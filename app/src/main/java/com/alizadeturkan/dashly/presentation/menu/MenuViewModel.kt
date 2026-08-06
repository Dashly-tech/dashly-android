package com.alizadeturkan.dashly.presentation.menu

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.usecase.menu.GetMenuByRestaurantId
import com.alizadeturkan.dashly.domain.usecase.restaurant.GetRestaurantByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val getMenuByRestaurantId: GetMenuByRestaurantId,
    private val getRestaurantByIdUseCase: GetRestaurantByIdUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {
    private val _uiState = MutableStateFlow(MenuUiState())
    val uiState: StateFlow<MenuUiState> = _uiState.asStateFlow()

    init {
        val restaurantId = savedStateHandle.get<Int>("restaurantId")
        if (restaurantId != null){
            loadMenuList(restaurantId)
        }else{
            _uiState.update {
                it.copy(
                    isLoading = false,
                    error = "Restaurant ID not found"
                )
            }
        }
    }
    fun loadMenuList(restaurantId: Int){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val restaurantDeferred = async { getRestaurantByIdUseCase(restaurantId) }
            val menuDeferred = async { getMenuByRestaurantId(restaurantId) }

            val restaurantResult = restaurantDeferred.await()
            val menuResult = menuDeferred.await()

            when{
                restaurantResult is Resource.Error ->{
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = restaurantResult.message
                        )
                    }
                }

                menuResult is Resource.Error ->{
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = menuResult.message
                        )
                    }
                }
                restaurantResult is Resource.Success && menuResult is Resource.Success ->{
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            restaurant = restaurantResult.data,
                            menuItems = menuResult.data
                        )
                    }
                }
            }

        }
    }
}