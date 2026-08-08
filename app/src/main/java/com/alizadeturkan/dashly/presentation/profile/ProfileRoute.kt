package com.alizadeturkan.dashly.presentation.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProfileRoute(
    onNavigateToLogin: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(uiState.sessionExpired) {
        if (uiState.sessionExpired) {
            onNavigateToLogin()
        }
    }

    ProfileScreen(
        user = uiState.user,
        isLoading = uiState.isLoading,
        error = uiState.error,
        onLogoutClick = { viewModel.onLogoutClick(onLoggedOut = onNavigateToLogin) },
        onRetryClick = { viewModel.loadProfile() }
    )
}