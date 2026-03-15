package com.sn0w.suisei.mobile.data.remote.dto

data class LoginRequest(
    val identifier: String,
    val password: String
)

data class LoginData(
    val identifier: String,
    val token: String,
    val message: String
)