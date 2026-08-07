package com.alizadeturkan.dashly.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init {
        loadCart()
    }

    fun loadCart() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = cartRepository.getCart()) {
                is Resource.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            items = result.data.items,
                            total = result.data.total
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }
                is Resource.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    fun onIncrement(cartItemId: Int) {
        viewModelScope.launch {
            when (val result = cartRepository.incrementItem(cartItemId)) {
                is Resource.Success -> _uiState.update {
                    it.copy(items = result.data.items, total = result.data.total, error = null)
                }
                is Resource.Error -> _uiState.update { it.copy(error = result.message) }
                is Resource.Loading -> Unit
            }
        }
    }

    fun onDecrement(cartItemId: Int) {
        viewModelScope.launch {
            when (val result = cartRepository.decrementItem(cartItemId)) {
                is Resource.Success -> _uiState.update {
                    it.copy(items = result.data.items, total = result.data.total, error = null)
                }
                is Resource.Error -> _uiState.update { it.copy(error = result.message) }
                is Resource.Loading -> Unit
            }
        }
    }

    fun onRemove(cartItemId: Int) {
        viewModelScope.launch {
            when (val result = cartRepository.removeItem(cartItemId)) {
                is Resource.Success -> _uiState.update {
                    it.copy(items = result.data.items, total = result.data.total, error = null)
                }
                is Resource.Error -> _uiState.update { it.copy(error = result.message) }
                is Resource.Loading -> Unit
            }
        }
    }

    fun onClearCart() {
        viewModelScope.launch {
            when (val result = cartRepository.clearCart()) {
                is Resource.Success -> _uiState.update {
                    it.copy(items = emptyList(), total = 0.0, error = null)
                }
                is Resource.Error -> _uiState.update { it.copy(error = result.message) }
                is Resource.Loading -> Unit
            }
        }
    }
}