package com.abood.ecommerce.data.remote.dto.ecommerce.order

import kotlinx.serialization.Serializable


@Serializable
data class CreateOrderResponse(
    val success: Boolean,
    val message: String,
    val data: OrderDto? = null,
    val errors: OrderErrorDto? = null
)