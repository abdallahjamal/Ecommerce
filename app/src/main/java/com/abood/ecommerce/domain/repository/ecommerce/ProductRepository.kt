package com.abood.ecommerce.domain.repository.ecommerce

import com.abood.ecommerce.domain.model.product.Product

interface ProductRepository {
    suspend fun getProducts(page: Int = 1): List<Product>
}