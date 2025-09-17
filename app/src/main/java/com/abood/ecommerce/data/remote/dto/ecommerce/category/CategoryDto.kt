package com.abood.ecommerce.data.remote.dto.ecommerce.category

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    val name: String,
    val slug: String
)
