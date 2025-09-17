package com.abood.ecommerce.domain.model.product

import com.abood.ecommerce.domain.model.category.Category

data class Product(
    val id: String,
    val name: String,
    val slug: String,
    val description: String,
    val price: Double,
    val stock: Int,
    val detailUrl : String?,
    val thumbnail: String?,
    val category: Category,
    val tags: List<String>,
    val rating: Rating
)