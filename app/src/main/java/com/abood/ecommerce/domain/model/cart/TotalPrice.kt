package com.abood.ecommerce.domain.model.cart



data class TotalPrice(
    val withoutDiscount: Double,
    val withDiscount: Double
)