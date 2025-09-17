package com.abood.ecommerce.domain.usecase.ecommerce.home

import com.abood.ecommerce.domain.repository.ecommerce.CategoryRepository

class GetCategoriesUseCase(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke() = repository.getCategories()
}