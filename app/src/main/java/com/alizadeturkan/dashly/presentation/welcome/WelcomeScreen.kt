package com.alizadeturkan.dashly.presentation.welcome

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alizadeturkan.dashly.presentation.components.AppTitle
import com.alizadeturkan.dashly.presentation.components.GradientButton
import com.alizadeturkan.dashly.presentation.components.SecondaryButton
import com.alizadeturkan.dashly.presentation.components.TopBar
import com.alizadeturkan.dashly.ui.theme.BackgroundColor

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        TopBar(
            onMenuClick = {},
            onLogoClick = {},
            onLoginClick = {},
            onRegisterClick = {},
            onCartClick = {}
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppTitle(
                "Dashly",
                modifier = Modifier,
                style = MaterialTheme.typography.titleMedium.merge(
                    TextStyle(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFF8A00),
                                Color(0xFFFF3D81)
                            )
                        )
                    )
                ),
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Your favorite food delivery app",
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                GradientButton(
                    "View Full App",
                    onClick = {}
                )
                Spacer(modifier = Modifier.width(12.dp))
                SecondaryButton(
                    "Browse Dishes",
                    onClick = {}
                )
            }
        }
    }
}

@Preview
@Composable
fun WelcomeScreenPreview() = WelcomeScreen()
