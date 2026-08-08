package com.alizadeturkan.dashly.presentation.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alizadeturkan.dashly.core.components.AppTitle
import com.alizadeturkan.dashly.core.components.GradientButton
import com.alizadeturkan.dashly.core.theme.BackgroundColor
import com.alizadeturkan.dashly.domain.model.CartItemUiModel
import com.alizadeturkan.dashly.presentation.cart.components.CartItemRow

@Composable
fun CartScreen(
    items: List<CartItemUiModel>,
    total: Double,
    isLoading: Boolean,
    error: String?,
    onCloseClick: () -> Unit,
    onIncrement: (Int) -> Unit,
    onDecrement: (Int) -> Unit,
    onRemove: (Int) -> Unit,
    onCheckoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTitle(
                text = "Your Cart",
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFFF8A00), Color(0xFFFF3D81))
                ),
                fontSize = 24.sp
            )

            IconButton(onClick = onCloseClick) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close Cart",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFFFF8A00))
                }
            }

            error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            items.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Your cart is empty",
                        color = Color.LightGray,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrement = { onIncrement(item.id) },
                            onDecrement = { onDecrement(item.id) },
                            onRemove = { onRemove(item.id) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFF1E2F48))
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Total:",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                    AppTitle(
                        text = "$${"%.2f".format(total)}",
                        brush = Brush.horizontalGradient(
                            listOf(Color(0xFFFF8A00), Color(0xFFFF3D81))
                        ),
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                GradientButton(
                    text = "Proceed to Checkout",
                    onClick = onCheckoutClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartScreenPreview() {
    CartScreen(
        items = listOf(
            CartItemUiModel(
                id = 1,
                menuItemId = 101,
                name = "Salmon Nigiri",
                price = 14.80,
                image = "",
                quantity = 2,
                subtotal = 29.60
            ),
            CartItemUiModel(
                id = 2,
                menuItemId = 102,
                name = "Pepperoni Pizza",
                price = 11.99,
                image = "",
                quantity = 1,
                subtotal = 23.99
            ),
            CartItemUiModel(
                id = 3,
                menuItemId = 103,
                name = "Margherita Pizza",
                price = 12.99,
                image = "",
                quantity = 1,
                subtotal = 12.99
            )
        ),
        total = 54.58,
        isLoading = false,
        error = null,
        onCloseClick = {},
        onIncrement = {},
        onDecrement = {},
        onRemove = {},
        onCheckoutClick = {}
    )
}