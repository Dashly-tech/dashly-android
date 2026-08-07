package com.alizadeturkan.dashly.presentation.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner

@Composable
fun CartRoute(
    onCloseClick: () -> Unit,
    viewModel: CartViewModel = hiltViewModel(
        checkNotNull<ViewModelStoreOwner>(
            LocalViewModelStoreOwner.current
        ) {
                "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            }, null
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CartScreen(
        items = uiState.items,
        total = uiState.total,
        isLoading = uiState.isLoading,
        error = uiState.error,
        onCloseClick = onCloseClick,
        onIncrement = viewModel::onIncrement,
        onDecrement = viewModel::onDecrement,
        onRemove = viewModel::onRemove,
        onClearCart = viewModel::onClearCart
    )
}