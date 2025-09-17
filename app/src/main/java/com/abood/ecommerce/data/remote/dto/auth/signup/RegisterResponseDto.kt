package com.abood.ecommerce.data.remote.dto.auth.signup

import com.abood.ecommerce.data.remote.dto.auth.UserDto
import kotlinx.serialization.Serializable


@Serializable
data class RegisterResponseDto(
    val success: Boolean,
    val message: String,
    val data: RegisterDataWrapper? = null,
    val errors: Map<String, List<String>>? = null
)

