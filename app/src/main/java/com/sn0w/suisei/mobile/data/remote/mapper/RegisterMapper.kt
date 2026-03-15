package com.sn0w.suisei.mobile.data.remote.mapper

import com.sn0w.suisei.mobile.core.domain.RegisterModel
import com.sn0w.suisei.mobile.data.remote.dto.RegisterRequest

fun RegisterModel.toDto(): RegisterRequest = RegisterRequest(
    firstName = firstName,
    lastName = lastName,
    username = username,
    email = email,
    phoneNumber = phoneNumber,
    password = password,
)
