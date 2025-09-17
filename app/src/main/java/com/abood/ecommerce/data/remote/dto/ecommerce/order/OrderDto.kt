package com.abood.ecommerce.data.remote.dto.ecommerce.order

import kotlinx.serialization.Serializable


@Serializable
data class OrderDto(
    val order_id: String,
    val user: String,
    val quantity: Int,
    val order_date: String,
    val order_items: List<OrderItemDto>,
    val original_price: String,
    val total_price: String,
    val coupon: String?,
    val discount: String,
    val status: String
)