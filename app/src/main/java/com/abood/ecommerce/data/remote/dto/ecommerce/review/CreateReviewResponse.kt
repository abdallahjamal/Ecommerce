package com.abood.ecommerce.data.remote.dto.ecommerce.review

import kotlinx.serialization.Serializable


@Serializable
data class CreateReviewResponse(
    val success: Boolean,
    val message: String,
    val data: ReviewDto? = null,
    val errors: Map<String, List<String>>? = null
)