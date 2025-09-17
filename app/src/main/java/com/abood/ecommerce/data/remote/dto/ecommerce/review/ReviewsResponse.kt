package com.abood.ecommerce.data.remote.dto.ecommerce.review

import kotlinx.serialization.Serializable


@Serializable
data class ReviewsResponse(
    val success: Boolean,
    val message: String,
    val data: List<ReviewDto> = emptyList()
)