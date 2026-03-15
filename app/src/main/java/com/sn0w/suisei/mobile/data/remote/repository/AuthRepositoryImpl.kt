package com.sn0w.suisei.mobile.data.remote.repository

import com.sn0w.suisei.mobile.core.domain.LoginResult
import com.sn0w.suisei.mobile.core.domain.RegisterModel
import com.sn0w.suisei.mobile.core.domain.RegisterResult
import com.sn0w.suisei.mobile.core.repository.AuthRepository
import com.sn0w.suisei.mobile.data.remote.api.AuthApi
import com.sn0w.suisei.mobile.data.remote.dto.LoginRequest
import com.sn0w.suisei.mobile.data.remote.mapper.toDto
import jakarta.inject.Inject
import okio.IOException
import retrofit2.HttpException

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi
): AuthRepository {
    override suspend fun login(
        identifier: String,
        password: String
    ): Result<LoginResult> {
        return try {
            val response = authApi.login(LoginRequest(identifier, password))
            Result.success(
                LoginResult(
                    identifier = response.data.identifier,
                    token = response.data.token,
                    message = response.data.message
                )
            )
        } catch (e: HttpException) {
            Result.failure(Exception("Auth failed: ${e.message}"))
        } catch (e: IOException) {
            Result.failure(Exception("Internet connection lost: ${e.message}"))
        }
    }

    override suspend fun register(
        registerModel: RegisterModel
    ): Result<RegisterResult> {
        return try {
            val response = authApi.register(registerModel.toDto())
            Result.success(
                RegisterResult(
                    message = response.data.message
                )
            )
        } catch (e: HttpException) {
            Result.failure(Exception("Register user failed : ${e.message}"))
        } catch (e: IOException) {
            Result.failure(Exception("Internet connection lost: ${e.message}"))
        }
    }

}