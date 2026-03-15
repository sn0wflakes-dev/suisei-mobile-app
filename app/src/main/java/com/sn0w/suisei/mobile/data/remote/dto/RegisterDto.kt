package com.sn0w.suisei.mobile.data.remote.dto

data class RegisterRequest(
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val phoneNumber: String,
    val password: String
)

data class RegisterData(
    val message: String
)