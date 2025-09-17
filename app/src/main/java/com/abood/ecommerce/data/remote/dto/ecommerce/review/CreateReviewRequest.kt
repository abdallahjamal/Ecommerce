package com.abood.ecommerce.data.remote.dto.ecommerce.review

import kotlinx.serialization.Serializable


@Serializable
data class CreateReviewRequest(
    val rating: Int,
    val comment: String
)