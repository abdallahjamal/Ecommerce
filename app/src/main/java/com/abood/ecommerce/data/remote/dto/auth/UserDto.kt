package com.abood.ecommerce.data.remote.dto.auth

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int? = null,
    val username: String,
    val phone_number: String,
    val first_name: String,
    val last_name: String,
    val email: String,
    val profile_pic: String? = null
)