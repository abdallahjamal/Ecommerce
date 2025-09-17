package com.abood.ecommerce.data.remote.dto.ecommerce.cart

import kotlinx.serialization.Serializable


@Serializable
data class TotalPriceDto(
    val without_discount: Double,
    val with_discount: Double
)