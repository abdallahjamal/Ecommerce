package com.abood.ecommerce.domain.model.order

data class OrderUi(
    val id: String,
    val date: String,
    val status: String,
    val total: Double
)