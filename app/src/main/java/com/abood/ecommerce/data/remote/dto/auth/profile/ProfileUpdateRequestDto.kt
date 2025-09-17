package com.abood.ecommerce.data.remote.dto.auth.profile

import kotlinx.serialization.Serializable

@Serializable
data class ProfileUpdateRequestDto(
    val username: String? = null,
    val first_name: String? = null,
    val last_name: String? = null,
    val phone_number: String? = null,
    val profile_pic: String? = null
)