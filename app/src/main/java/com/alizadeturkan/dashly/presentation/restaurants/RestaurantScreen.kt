package com.alizadeturkan.dashly.presentation.restaurants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alizadeturkan.dashly.core.components.AppTitle
import com.alizadeturkan.dashly.core.theme.BackgroundColor
import com.alizadeturkan.dashly.domain.model.RestaurantItemUiModel
import com.alizadeturkan.dashly.presentation.restaurants.components.RestaurantItemCard

@Composable
fun RestaurantScreen(
    restaurantItems: List<RestaurantItemUiModel>,
    onRestaurantClick: (RestaurantItemUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppTitle(
                "All Restaurants",
                modifier = Modifier
                    .padding(bottom = 4.dp),
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFFFF8A00),
                        Color(0xFFFF3D81)
                    )
                ),
                fontSize = 26.sp
            )
        }

        items(
            items = restaurantItems,
            key = { item -> item.id }
        ) { item ->
            RestaurantItemCard(
                type = item.type,
                restaurantName = item.name,
                location = item.location,
                imageUrl = item.imageUrl,
                phoneNumber = item.phoneNumber,
                onClick = { onRestaurantClick(item) }
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MenuPreview() {
    val sample = listOf(
        RestaurantItemUiModel(
            id = "1",
            name = "Milli Restoran",
            type = "Azərbaycan",
            location = "Bakı, Nərimanov r.",
            phoneNumber = "+994501234567",
            imageUrl = "https://picsum.photos/600/400"
        ), RestaurantItemUiModel(
            id = "2",
            name = "Pizza Palace",
            type = "Italian",
            location = "Bakı, Nərimanov r.",
            phoneNumber = "+994501234567",
            imageUrl = "https://picsum.photos/600/400"
        )
    )

    RestaurantScreen(
        restaurantItems = sample,
        onRestaurantClick = {}
    )

}