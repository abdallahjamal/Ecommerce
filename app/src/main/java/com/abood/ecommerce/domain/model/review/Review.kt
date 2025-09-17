package com.abood.ecommerce.domain.model.review

data class Review(
    val id: Int,
    val user: String,
    val rating: Int,
    val comment: String,
    val created: String
)
