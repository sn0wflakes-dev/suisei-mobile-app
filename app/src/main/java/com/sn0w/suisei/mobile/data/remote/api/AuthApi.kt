package com.sn0w.suisei.mobile.data.remote.api

import com.sn0w.suisei.mobile.data.remote.dto.BaseResponse
import com.sn0w.suisei.mobile.data.remote.dto.LoginData
import com.sn0w.suisei.mobile.data.remote.dto.LoginRequest
import com.sn0w.suisei.mobile.data.remote.dto.RegisterData
import com.sn0w.suisei.mobile.data.remote.dto.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequest): BaseResponse<LoginData>

    @POST("/api/auth/register")
    suspend fun register(@Body request: RegisterRequest ): BaseResponse<RegisterData>
}