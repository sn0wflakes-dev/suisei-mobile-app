package com.sn0w.suisei.mobile.presentation.screen.auth

data class LoginUiState(
    val identifier: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val isSuccess: Boolean = false
)

data class RegisterUiState(
    val firstName: String = "",
    val lastName: String = "",
    val nameOnError: String = "",
    val username: String = "",
    val usernameOnError: String = "",
    val email: String = "",
    val emailOnError: String = "",
    val phoneNumber: String = "",
    val phoneNumberOnError: String = "",
    val password: String = "",
    val passwordOnError: String = "",
    val confirmPassword: String = "",
    val confirmPasswordOnError: String = "",
    val errorMessage: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false
)