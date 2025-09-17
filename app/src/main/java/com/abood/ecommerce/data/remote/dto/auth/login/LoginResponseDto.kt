package com.abood.ecommerce.data.remote.dto.auth.login

import kotlinx.serialization.Serializable


@Serializable
data class LoginResponseDto(
    val success: Boolean,
    val message: String,
    val data: LoginDataWrapperDto
)

