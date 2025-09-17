package com.abood.ecommerce.data.remote.dto.ecommerce.order

import com.abood.ecommerce.data.remote.dto.ecommerce.MetaDto
import kotlinx.serialization.Serializable

@Serializable
data class OrdersResponse(
    val success: Boolean,
    val message: String,
    val data: List<OrderDto>,
    val meta: MetaDto? = null
)