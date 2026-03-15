package com.sn0w.suisei.mobile.core.usecase

import com.sn0w.suisei.mobile.core.domain.LoginResult
import com.sn0w.suisei.mobile.core.domain.RegisterModel
import com.sn0w.suisei.mobile.core.domain.RegisterResult
import com.sn0w.suisei.mobile.core.repository.AuthRepository
import jakarta.inject.Inject

class AuthUsecase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend fun login(identifier: String, password: String): Result<LoginResult> {
        if (identifier.isEmpty() || password.isEmpty()) {
            return Result.failure(Exception("Username/Email or Password can't be null or empty"))
        }
        return authRepository.login(identifier, password)
    }

    suspend fun register(registerModel: RegisterModel): Result<RegisterResult> {
        val hasEmptyField = with(registerModel) {
            listOf(firstName, lastName, username, email, phoneNumber, password).any { it.isEmpty() }
        }
        if (hasEmptyField) {
            return Result.failure(Exception("All fields must be filled"))
        }
        return authRepository.register(registerModel)
    }
}