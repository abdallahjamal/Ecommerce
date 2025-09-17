package com.abood.ecommerce.data.remote.dto.ecommerce.product

import com.abood.ecommerce.data.remote.dto.ecommerce.category.CategoryDto
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val product_id: String,
    val name: String,
    val slug: String,
    val description: String,
    val price: String,
    val stock: Int,
    val thumbnail: String? = null,
    val detail_url: String,
    val category_detail: CategoryDto,
    val tags: List<String>,
    val rating: RatingDto
)