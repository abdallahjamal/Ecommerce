package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.domain.repository.ecommerce.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl@Inject constructor (
    private val api: ApiService
) : ProductRepository {
    override suspend fun getProducts(page: Int): List<Product> {
        val response = api.getProducts(page)
        return response.data.map { it.toDomain() }
    }
}