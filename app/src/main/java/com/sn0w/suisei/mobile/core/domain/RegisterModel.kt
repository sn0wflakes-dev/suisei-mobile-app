package com.sn0w.suisei.mobile.core.domain

data class RegisterModel(
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val phoneNumber: String,
    val password: String
)
