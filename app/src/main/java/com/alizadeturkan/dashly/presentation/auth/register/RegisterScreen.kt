package com.alizadeturkan.dashly.presentation.auth.register

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.alizadeturkan.dashly.core.components.AppTextField
import com.alizadeturkan.dashly.core.components.AppTitle
import com.alizadeturkan.dashly.core.components.GradientButton
import com.alizadeturkan.dashly.core.theme.BackgroundColor

@Composable
fun RegisterScreen(
    name: String,
    email: String,
    password: String,
    confirmPassword: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    nameError: String? = null,
    emailError: String? = null,
    passwordError: String? = null,
    confirmPasswordError: String? = null,
    generalError: String? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 420.dp),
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

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        AppTextField(
                            value = name,
                            onValueChange = onNameChange,
                            label = "Name",
                            placeholder = "Enter your name"
                        )
                        if (nameError != null) {
                            Text(
                                text = nameError,
                                color = Color(0xFFFF5252),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        AppTextField(
                            value = email,
                            onValueChange = onEmailChange,
                            label = "Email",
                            placeholder = "Enter your email"

                        )
                        if (emailError != null) {
                            Text(
                                text = emailError,
                                color = Color(0xFFFF5252),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        AppTextField(
                            value = password,
                            onValueChange = onPasswordChange,
                            label = "Password",
                            placeholder = "Enter your password",
                            isPassword = true
                        )
                        if (passwordError != null) {
                            Text(
                                text = passwordError,
                                color = Color(0xFFFF5252),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        AppTextField(
                            value = confirmPassword,
                            onValueChange = onConfirmPasswordChange,
                            label = "Confirm Password",
                            placeholder = "Re-enter your password",
                            isPassword = true
                        )
                        if (confirmPasswordError != null) {
                            Text(
                                text = confirmPasswordError,
                                color = Color(0xFFFF5252),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    if (generalError != null) {
                        Text(
                            text = generalError,
                            color = Color(0xFFFF5252),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color(0xFFFFA000)
                        )
                    } else {
                        GradientButton(
                            text = "Register",
                            onClick = {

                                if (!isLoading) onRegisterClick()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }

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
                            contentPadding = PaddingValues(0.dp),
                            enabled = !isLoading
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
fun RegisterScreenPreview() {
    RegisterScreen(
        name = "",
        email = "",
        password = "",
        confirmPassword = "",
        onNameChange = {},
        onEmailChange = {},
        onPasswordChange = {},
        onConfirmPasswordChange = {},
        onLoginClick = {},
        onRegisterClick = {}
    )
}

@Preview(name = "With errors")
@Composable
fun RegisterScreenErrorPreview() {
    RegisterScreen(
        name = "",
        email = "invalid-email",
        password = "123",
        confirmPassword = "1234",
        onNameChange = {},
        onEmailChange = {},
        onPasswordChange = {},
        onConfirmPasswordChange = {},
        onLoginClick = {},
        onRegisterClick = {},
        nameError = "Name is required",
        emailError = "Enter a valid email",
        passwordError = "Password must be at least 6 characters",
        confirmPasswordError = "Passwords do not match"
    )
}

@Preview(name = "Loading")
@Composable
fun RegisterScreenLoadingPreview() {
    RegisterScreen(
        name = "",
        email = "",
        password = "",
        confirmPassword = "",
        onNameChange = {},
        onEmailChange = {},
        onPasswordChange = {},
        onConfirmPasswordChange = {},
        onLoginClick = {},
        onRegisterClick = {},
        isLoading = true
    )
}