package com.alizadeturkan.dashly.presentation.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alizadeturkan.dashly.core.theme.BackgroundColor
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel

@Composable
fun MenuRoute(
    onAddToCartClick: (MenuItemUiModel) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MenuViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFFFF8A00)
                )
            }
            uiState.error != null -> {
                Text(
                    text = uiState.error ?: "An unexpected error occurred",
                    color = Color.Red,
                    fontSize = 16.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            else -> {
                uiState.restaurant?.let { restaurant ->
                    MenuScreen(
                        restaurant = restaurant,
                        menuItems = uiState.menuItems,
                        onAddToCartClick = onAddToCartClick
                    )
                }
            }
        }
    }
}