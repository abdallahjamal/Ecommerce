package com.abood.ecommerce.data.remote.dto.ecommerce.cart

import kotlinx.serialization.Serializable



@Serializable
data class CartResponse(
    val success: Boolean,
    val message: String,
    val data: CartDataWrapperDto? = null
)


