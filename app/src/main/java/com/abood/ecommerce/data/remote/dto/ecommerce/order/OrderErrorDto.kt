package com.abood.ecommerce.data.remote.dto.ecommerce.order

import kotlinx.serialization.Serializable


@Serializable
data class OrderErrorDto(
    val error: String
)