package com.sn0w.suisei.mobile.core.usecase

import com.sn0w.suisei.mobile.core.domain.LoginResult
import com.sn0w.suisei.mobile.core.repository.AuthRepository
import jakarta.inject.Inject

class AuthUsecase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(identifier: String, password: String): Result<LoginResult> {
        if (identifier.isEmpty() || password.isEmpty()) {
            return Result.failure(Exception("Username/Email or Password can't be null or empty"))
        }
        return authRepository.login(identifier, password)
    }
}