package com.alizadeturkan.dashly.presentation.category

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.systemGesturesPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.alizadeturkan.dashly.domain.Category

@Composable
fun CategoryItem(
    category: Category,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.4f)
            .aspectRatio(0.8f),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
//        border = BorderStroke(1.dp, Color(0xFF3A3A3A))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
        ){
//            AsyncImage(
//            )
            Column(
                modifier = Modifier
                    .align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = category.icon,
                    fontSize = 42.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = category.name,
                    color = Color(0xFFFF7A00),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview
@Composable
fun CategoryItemPreview() {
    CategoryItem(
        category = Category(
            id = 1,
            name = "Pizza",
            icon = "🍕"
        ),
    )
}