package com.sn0w.suisei.mobile.core.repository

import com.sn0w.suisei.mobile.core.domain.LoginResult
import com.sn0w.suisei.mobile.core.domain.RegisterModel
import com.sn0w.suisei.mobile.core.domain.RegisterResult

interface AuthRepository {
    suspend fun login(identifier: String, password: String): Result<LoginResult>
    suspend fun register(registerModel: RegisterModel) : Result<RegisterResult>
}