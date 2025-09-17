package com.abood.ecommerce.data.remote.dto.ecommerce

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T,
    val meta: MetaDto? = null
)