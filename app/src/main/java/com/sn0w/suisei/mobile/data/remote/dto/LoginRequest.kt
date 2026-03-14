package com.sn0w.suisei.mobile.data.remote.dto

data class LoginRequest(
    val identifier: String,
    val password: String
)

data class LoginResponse(
    val meta: Meta,
    val data: Data,
    val error: Error,
    val path: String
)

data class Meta(
    val requestId: String,
    val timestamp: String,
)

data class Data (
    val identifier: String,
    val token: String,
    val message: String
)

data class Error(
    val errorCode: String,
    val message: String
)