package com.alizadeturkan.dashly.presentation.auth.login

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LoginRoute(
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            Toast.makeText(context, "Login successful!", Toast.LENGTH_SHORT).show()
            onLoginSuccess()
        }
    }

    LoginScreen(
        uiState = uiState,
        onEmailChange = { email ->
            viewModel.onEvent(LoginUiEvent.EmailChanged(email))
        },
        onPasswordChange = { password ->
            viewModel.onEvent(LoginUiEvent.PasswordChanged(password))
        },
        onLoginClick = {
            viewModel.onEvent(LoginUiEvent.LoginClicked)
        },
        onRegisterClick = onNavigateToRegister,
        modifier = modifier
    )
}