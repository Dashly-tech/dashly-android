package com.alizadeturkan.dashly.presentation.auth.register

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RegisterRoute(
    onNavigateToLogin: () -> Unit,
    onRegisterSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT).show()
            onRegisterSuccess()
        }
    }

    RegisterScreen(
        uiState = uiState,
        onNameChange = { name ->
            viewModel.onEvent(RegisterUiEvent.NameChanged(name))
        },
        onEmailChange = { email ->
            viewModel.onEvent(RegisterUiEvent.EmailChanged(email))
        },
        onPasswordChange = { password ->
            viewModel.onEvent(RegisterUiEvent.PasswordChanged(password))
        },
        onLoginClick = onNavigateToLogin,
        onRegisterClick = {
            viewModel.onEvent(RegisterUiEvent.RegisterClicked)
        },
        modifier = modifier
    )
}