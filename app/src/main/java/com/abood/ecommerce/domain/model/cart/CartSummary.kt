package com.abood.ecommerce.domain.model.cart

data class CartSummary(
    val subtotal: Double,
    val shipping: Double,
    val total: Double,
    val discount: Double = 0.0,
    val itemCount: Int
)