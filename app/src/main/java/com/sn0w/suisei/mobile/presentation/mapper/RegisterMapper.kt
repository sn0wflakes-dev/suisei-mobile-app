package com.sn0w.suisei.mobile.presentation.mapper

import com.sn0w.suisei.mobile.core.domain.RegisterModel
import com.sn0w.suisei.mobile.presentation.screen.auth.RegisterUiState

fun RegisterUiState.toDomain(): RegisterModel = RegisterModel(
    firstName = firstName,
    lastName = lastName,
    username = username,
    email = email,
    phoneNumber = phoneNumber,
    password = password
)
