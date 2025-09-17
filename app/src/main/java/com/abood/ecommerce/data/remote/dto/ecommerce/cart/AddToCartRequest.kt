package com.abood.ecommerce.data.remote.dto.ecommerce.cart

import kotlinx.serialization.Serializable


@Serializable
data class AddToCartRequest(
    val quantity: Int
)
