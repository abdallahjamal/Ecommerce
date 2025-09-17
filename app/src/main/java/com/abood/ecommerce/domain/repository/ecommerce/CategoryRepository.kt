package com.abood.ecommerce.domain.repository.ecommerce

import com.abood.ecommerce.domain.model.category.Category

interface CategoryRepository {
    suspend fun getCategories(): List<Category>
}