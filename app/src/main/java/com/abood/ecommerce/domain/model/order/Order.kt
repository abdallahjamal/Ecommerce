package com.abood.ecommerce.domain.model.order

data class Order(
    val orderId: String,
    val user: String,
    val quantity: Int,
    val orderDate: String,
    val items: List<OrderItem>,
    val originalPrice: Double,
    val totalPrice: Double,
    val coupon: String?,
    val discount: Double?,
    val status: String
)