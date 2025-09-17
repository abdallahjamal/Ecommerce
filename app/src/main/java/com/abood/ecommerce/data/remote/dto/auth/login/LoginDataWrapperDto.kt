package com.abood.ecommerce.data.remote.dto.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginDataWrapperDto(
    val message: String,
    val data: TokenDto
)