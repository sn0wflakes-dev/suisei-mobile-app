package com.sn0w.suisei.mobile.presentation.screen.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sn0w.suisei.mobile.core.usecase.AuthUsecase
import com.sn0w.suisei.mobile.presentation.screen.auth.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUsecase: AuthUsecase
) : ViewModel() {
    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onIdentifierChange(value: String) {
        uiState = uiState.copy(identifier = value, errorMessage = "")
    }

    fun onPasswordChange(value: String) {
        uiState = uiState.copy(password = value, errorMessage = "")
    }

    fun login() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = "")
            loginUsecase.login(uiState.identifier, uiState.password)
                .onSuccess { result -> uiState = uiState.copy(
                    isLoading = false,
                    isSuccess = true
                )}
                .onFailure { error -> uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Login failed"
                ) }
        }
    }
}
