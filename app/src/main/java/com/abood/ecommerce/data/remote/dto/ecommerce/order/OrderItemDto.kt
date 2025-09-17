package com.abood.ecommerce.data.remote.dto.ecommerce.order

import com.abood.ecommerce.data.remote.dto.ecommerce.product.ProductDto
import kotlinx.serialization.Serializable


@Serializable
data class OrderItemDto(
    val product: ProductDto,
    val quantity: Int,
    val price: String
)