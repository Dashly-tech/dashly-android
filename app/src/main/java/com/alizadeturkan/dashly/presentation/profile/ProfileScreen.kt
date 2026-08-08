package com.alizadeturkan.dashly.presentation.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.alizadeturkan.dashly.domain.model.UserUiModel

@Composable
fun ProfileScreen(
    user: UserUiModel?,
    isLoading: Boolean,
    error: String?,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)
    ) {
        AppTitle(
            text = "Profile",
            brush = Brush.horizontalGradient(listOf(Color(0xFFFF8A00), Color(0xFFFF3D81))),
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFFFF8A00))
                }
            }

            error != null -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    GradientButton(text = "Yenidən cəhd et", onClick = onRetryClick)
                }
            }

            user != null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF17233D)),
                    border = BorderStroke(1.dp, Color(0xFF334766)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ProfileField(label = "Ad", value = user.name ?: "—")
                        ProfileField(label = "Email", value = user.email ?: "—")
                        if (user.role != null) {
                            ProfileField(label = "Rol", value = user.role)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

//                GradientButton(
//                    text = "Çıxış et",
//                    onClick = onLogoutClick,
//                    modifier = Modifier.fillMaxWidth()
//                )
            }
        }
    }
}

@Composable
private fun ProfileField(label: String, value: String) {
    Column {
        Text(text = label, color = Color.Gray, style = MaterialTheme.typography.labelMedium)
        Text(
            text = value,
            color = Color.White,
            fontWeight = FontWeight.Medium,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}


@Preview(showBackground = true, name = "Success State")
@Composable
private fun ProfileScreenPreview() {
    ProfileScreen(
        user = UserUiModel(
            id = 1,
            name = "Türkan Əlizadə",
            email = "turkan@example.com",
            role = "Customer",
            isActive = true,
            createdAt = "2026-01-01",
            updatedAt = "2026-01-01"
        ),
        isLoading = false,
        error = null,
        onRetryClick = {}
    )
}