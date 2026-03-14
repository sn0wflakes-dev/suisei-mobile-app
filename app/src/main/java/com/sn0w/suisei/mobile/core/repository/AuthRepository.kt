package com.sn0w.suisei.mobile.core.repository

import com.sn0w.suisei.mobile.core.domain.LoginResult

interface AuthRepository {
    suspend fun login(identifier: String, password: String): Result<LoginResult>
}