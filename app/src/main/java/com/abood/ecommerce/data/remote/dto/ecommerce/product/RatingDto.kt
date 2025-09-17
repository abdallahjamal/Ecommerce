package com.abood.ecommerce.data.remote.dto.ecommerce.product

import kotlinx.serialization.Serializable

@Serializable
data class RatingDto(
    val average: Double,
    val count: Int
)