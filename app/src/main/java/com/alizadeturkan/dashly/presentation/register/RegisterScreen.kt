package com.alizadeturkan.dashly.presentation.register

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alizadeturkan.dashly.presentation.components.AppTextField
import com.alizadeturkan.dashly.presentation.components.AppTitle
import com.alizadeturkan.dashly.presentation.components.GradientButton
import com.alizadeturkan.dashly.presentation.components.TopBar
import com.alizadeturkan.dashly.ui.theme.BackgroundColor

@Composable
fun RegisterScreen(
    name: String,
    email: String,
    password: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onMenuClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onLogoClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        TopBar(
            onMenuClick = onMenuClick,
            onLoginClick = onLoginClick,
            onRegisterClick = onRegisterClick,
            onCartClick = onCartClick,
            onLogoClick = onLogoClick
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF17233D)
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = Color(0xFF334766)
                ),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    AppTitle(
                        text = "Register",
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color(0xFFFF8A00),
                                Color(0xFFFF3D81)
                            ),
                        ),
                        fontSize = 26.sp
                    )
                    AppTextField(
                        value = name,
                        onValueChange = onNameChange,
                        label = "Name",
                        placeholder = "Enter your name"
                    )

                    AppTextField(
                        value = email,
                        onValueChange = onEmailChange,
                        label = "Email",
                        placeholder = "Enter your email"
                    )

                    AppTextField(
                        password,
                        onValueChange = onPasswordChange,
                        label = "Password",
                        placeholder = "Enter your password",
                        isPassword = true
                    )

                    GradientButton(
                        text = "Register",
                        onClick = onRegisterClick,
                        modifier = Modifier
                            .fillMaxWidth()
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Already have an account?",
                            color = Color.LightGray,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        TextButton(
                            onClick = onLoginClick,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = " Login",
                                color = Color(0xFFFFA000)
                            )
                        }
                    }

                }
            }
        }
    }
}

@Preview
@Composable
fun RegisterScreen() {
    RegisterScreen(
        name = "",
        email = "",
        password = "",
        onNameChange = {},
        onEmailChange = {},
        onPasswordChange = {},
        onLoginClick = {},
        onRegisterClick = {}
    )
}