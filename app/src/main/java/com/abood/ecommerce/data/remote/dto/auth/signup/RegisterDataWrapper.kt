package com.abood.ecommerce.data.remote.dto.auth.signup

import com.abood.ecommerce.data.remote.dto.auth.UserDto
import kotlinx.serialization.Serializable

@Serializable
data class RegisterDataWrapper(
    val message: String,
    val data: UserDto
)