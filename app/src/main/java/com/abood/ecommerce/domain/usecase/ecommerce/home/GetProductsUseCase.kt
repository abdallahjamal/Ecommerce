package com.abood.ecommerce.domain.usecase.ecommerce.home

import com.abood.ecommerce.domain.repository.ecommerce.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(page: Int = 1) = repository.getProducts(page)
}