package com.abood.ecommerce.data.remote.dto.ecommerce

import kotlinx.serialization.Serializable

@Serializable
data class PaginationDto(
    val next: String? = null,
    val previous: String? = null,
    val count: Int,
    val current_page: Int,
    val total_pages: Int,
    val page_size: Int
)