package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.AddToCartRequest
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.CartDataWrapperDto
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.cart.Cart
import com.abood.ecommerce.domain.model.cart.CartItem
import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import javax.inject.Inject


class CartRepositoryImpl @Inject constructor(
    private val api: ApiService
) : CartRepository {

    override suspend fun getCart(): Result<Cart> {
        return try {
            val response = api.getCart()
            if (response.success && response.data != null) {
                Result.success(response.data.toDomain())
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addToCart(productId: String, quantity: Int): String {
        val response = api.addToCart(productId, AddToCartRequest(quantity))
        return response.data?.message ?: "Unknown error"
    }

    override suspend fun removeFromCart(productId: String): String {
        val response = api.removeCart(productId)
        return response.data?.message ?: "Unknown error"
    }



    override suspend fun fetchCart() {
        api.getCart()
    }
}
