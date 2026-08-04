package com.alizadeturkan.dashly.presentation.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alizadeturkan.dashly.core.components.AppTitle
import com.alizadeturkan.dashly.core.theme.BackgroundColor
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel
import com.alizadeturkan.dashly.domain.model.RestaurantUiModel

@Composable
fun MenuScreen(
    restaurant: RestaurantUiModel,
    menuItems: List<MenuItemUiModel>,
    onAddToCartClick: (MenuItemUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            RestaurantItemCardMenu(
                type = restaurant.type,
                restaurantName = restaurant.name,
                location = restaurant.location,
                phoneNumber = restaurant.phoneNumber,
                imageUrl = restaurant.imageUrl
            )
        }

        item {
            AppTitle(
                "Menu",
                modifier = Modifier,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFFFF8A00),
                        Color(0xFFFF3D81)
                    )
                ),
                fontSize = 24.sp
            )
        }

        items(
            items = menuItems,
            key = { item -> item.id }
        ) { item ->
            MenuItemCard(
                title = item.title,
                restaurantName = item.restaurantName,
                location = item.location,
                price = item.price,
                imageUrl = item.imageUrl,
                onAddToCartClick = { onAddToCartClick(item) }
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MenuPreview() {
    val sampleRestaurant = RestaurantUiModel(
        id = "1",
        name = "Milli Restoran",
        type = "Azərbaycan",
        location = "Bakı, Nərimanov r.",
        phoneNumber = "+994501234567",
        imageUrl = "https://picsum.photos/600/400"
    )

    val sampleMenuItems = listOf(
        MenuItemUiModel(
            id = "m1",
            title = "Margherita Pizza",
            restaurantName = "Milli Restoran",
            location = "Bakı, Nərimanov r.",
            price = "$12.99",
            imageUrl = "https://picsum.photos/600/400"
        ),
        MenuItemUiModel(
            id = "m2",
            title = "Pepperoni Pizza",
            restaurantName = "Milli Restoran",
            location = "Bakı, Nərimanov r.",
            price = "$14.99",
            imageUrl = "https://picsum.photos/600/400"
        )
    )

    MenuScreen(
        restaurant = sampleRestaurant,
        menuItems = sampleMenuItems,
        onAddToCartClick = {}
    )

}