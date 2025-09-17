package com.abood.ecommerce.data.remote.dto.auth.signup

import kotlinx.serialization.Serializable


@Serializable
data class RegisterRequestDto(
    val username: String,
    val phone_number: String,
    val first_name: String,
    val last_name: String,
    val email: String,
    val password: String,
    val re_password: String
)