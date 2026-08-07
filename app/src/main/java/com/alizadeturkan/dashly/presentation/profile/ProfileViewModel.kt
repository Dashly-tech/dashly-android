package com.alizadeturkan.dashly.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizadeturkan.dashly.core.data.Resource
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, sessionExpired = false) }
            when (val result = authRepository.getProfile()) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isLoading = false, user = result.data) }
                }
                is Resource.Error -> {
                    val is401 = (result.exception as? HttpException)?.code() == 401
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = if (is401) null else result.message,
                            sessionExpired = is401
                        )
                    }
                }
                is Resource.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    fun onLogoutClick(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()

            onLoggedOut()
        }
    }
}