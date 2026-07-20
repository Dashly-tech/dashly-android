package com.alizadeturkan.dashly.presentation.auth.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.alizadeturkan.dashly.presentation.auth.login.LoginScreen
import com.alizadeturkan.dashly.presentation.auth.login.LoginUiState
import com.alizadeturkan.dashly.presentation.auth.login.LoginViewModel
import com.alizadeturkan.dashly.presentation.auth.register.RegisterScreen
import com.alizadeturkan.dashly.presentation.auth.register.RegisterUiState
import com.alizadeturkan.dashly.presentation.auth.register.RegisterViewModel

fun NavGraphBuilder.authGraph(
    navController: NavController,
    onAuthSuccess: () -> Unit
) {
    navigation<AuthGraph>(startDestination = LoginRoute) {
        composable<LoginRoute> {
            val viewModel: LoginViewModel = viewModel()
            val uiState: LoginUiState by viewModel.uiState.collectAsStateWithLifecycle()

            LoginScreen(
                email = uiState.email,
                password = uiState.password,
                onEmailChange = viewModel::onEmailChange,
                onPasswordChange = viewModel::onPasswordChange,
                onLoginClick = { viewModel.onLoginClick(onAuthSuccess) },
                onRegisterClick = {
                    navController.navigate(RegisterRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }
        composable<RegisterRoute> {
            val viewModel: RegisterViewModel = viewModel()
            val uiState: RegisterUiState by viewModel.uiState.collectAsStateWithLifecycle()

            RegisterScreen(
                name = uiState.name,
                email = uiState.email,
                password = uiState.password,
                onNameChange = viewModel::onNameChange,
                onEmailChange = viewModel::onEmailChange,
                onPasswordChange = viewModel::onPasswordChange,
                onLoginClick = {
                    navController.navigate(LoginRoute) {
                        popUpTo(RegisterRoute) { inclusive = true }
                    }
                },
                onRegisterClick = { viewModel.onRegisterClick(onAuthSuccess) }

            )
        }
    }
}