package com.sn0w.suisei.mobile.data.remote.dto

data class Meta(
    val requestId: String,
    val timestamp: String,
)

data class Error(
    val errorCode: String,
    val message: String
)

data class BaseResponse<T>(
    val meta: Meta,
    val data: T,
    val error: Error,
    val path: String
)
