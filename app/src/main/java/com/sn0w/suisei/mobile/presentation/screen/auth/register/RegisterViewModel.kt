package com.sn0w.suisei.mobile.presentation.screen.auth.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sn0w.suisei.mobile.core.usecase.AuthUsecase
import com.sn0w.suisei.mobile.presentation.mapper.toDomain
import com.sn0w.suisei.mobile.presentation.screen.auth.RegisterUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUsecase: AuthUsecase
) : ViewModel() {
    var uiState by mutableStateOf(RegisterUiState())
        private set

    fun onFirstNameChange(value: String) {
        val errorMessage = when {
            uiState.firstName.isEmpty() -> "First name or last name can't be null or empty"
            else -> ""
        }

        uiState = uiState.copy(
            firstName = value,
            nameOnError = errorMessage,
        )
    }

    fun onLastNameChange(value: String) {
        val errorMessage = when {
            uiState.lastName.isEmpty() -> "Last name or last name can't be null or empty"
            else -> ""
        }

        uiState = uiState.copy(
            lastName = value,
            nameOnError = errorMessage
        )
    }

    fun onUsernameChange(value: String) {
        val errorMessage = when {
            uiState.username.isEmpty() -> "Username can't be null or empty"
            else -> ""
        }

        uiState = uiState.copy(
            username = value,
            usernameOnError = errorMessage
        )
    }

    fun onEmailChange(value: String) {
        val errorMessage = when {
            uiState.email.isEmpty() -> "Email address can't be null or empty"
            else -> ""
        }

        uiState = uiState.copy(
            email = value,
            emailOnError = errorMessage
        )
    }

    fun onPhoneNumberChange(value: String) {
        val errorMessage = when {
            uiState.phoneNumber.isEmpty() -> "Phone number can't be null or empty"
            else -> ""
        }
        uiState = uiState.copy(
            phoneNumber = value,
            phoneNumberOnError = errorMessage
        )
    }

    fun onPasswordChange(value: String) {
        val errorMessage = when {
            uiState.password.isEmpty() -> "Password can't be null or empty"
            else -> ""
        }

        uiState = uiState.copy(
            password = value,
            passwordOnError = errorMessage,
        )
    }

    fun onConfirmPasswordChange(value: String) {
        val errorMessage = when {
            uiState.confirmPassword.isEmpty() -> "Password can't be null or empty"
            value != uiState.password -> "Password don't match"
            else -> ""
        }

        uiState = uiState.copy(
            confirmPassword = value,
            confirmPasswordOnError = errorMessage,
        )
    }

    fun validatePassword(): Boolean {
        var isValid = true
        if (uiState.password != uiState.confirmPassword) {
            uiState = uiState.copy(
                confirmPasswordOnError = "Password does not match"
            )
            isValid = false
        }

        return isValid
    }

    fun register() {
        if (!validatePassword()) return

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = "")
            registerUsecase.register(uiState.toDomain())
                .onSuccess { result -> uiState = uiState.copy(
                    isLoading = false,
                    isSuccess = true
                )}
                .onFailure { error -> uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Register failed"
                ) }
        }
    }
}