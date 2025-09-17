package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.category.Category
import com.abood.ecommerce.domain.repository.ecommerce.CategoryRepository
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val api: ApiService
) : CategoryRepository {
    override suspend fun getCategories(): List<Category> {
        val response = api.getCategories()
        return response.data.map { it.toDomain() }
    }
}