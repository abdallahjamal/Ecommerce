package com.abood.ecommerce.data.remote.dto.ecommerce.order

import kotlinx.serialization.Serializable


@Serializable
data class OrderResponse(
    val success: Boolean,
    val message: String,
    val data: OrderDto
)
