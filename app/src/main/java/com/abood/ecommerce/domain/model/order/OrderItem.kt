package com.abood.ecommerce.domain.model.order

import com.abood.ecommerce.domain.model.product.Product

data class OrderItem(
    val product: Product,
    val quantity: Int,
    val price: Double
)