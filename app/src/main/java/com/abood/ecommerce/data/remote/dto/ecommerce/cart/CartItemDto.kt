package com.abood.ecommerce.data.remote.dto.ecommerce.cart

import com.abood.ecommerce.data.remote.dto.ecommerce.product.ProductDto
import kotlinx.serialization.Serializable


@Serializable
data class CartItemDto(
    val product: ProductDto,
    val quantity: Int,
    val total_price: String
)