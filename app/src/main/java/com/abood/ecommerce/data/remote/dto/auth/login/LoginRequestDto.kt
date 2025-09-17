package com.abood.ecommerce.data.remote.dto.auth.login

import kotlinx.serialization.Serializable


@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String
)