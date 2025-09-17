package com.abood.ecommerce.data.remote.dto.auth.profile

import com.abood.ecommerce.data.remote.dto.auth.UserDto
import kotlinx.serialization.Serializable

@Serializable
data class ProfileUpdateResponseDto(
    val success: Boolean,
    val message: String,
    val data: UserDto
)