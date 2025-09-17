package com.abood.ecommerce.data.remote.dto.ecommerce.review

import kotlinx.serialization.Serializable


@Serializable
data class ReviewDto(
    val id: Int,
    val user: String,
    val rating: Int,
    val comment: String,
    val created: String
)