package com.abood.ecommerce.data.remote.dto.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class TokenDto(
    val access: String,
    val refresh: String
)
