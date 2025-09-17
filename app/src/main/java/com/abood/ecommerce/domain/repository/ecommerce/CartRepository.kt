package com.abood.ecommerce.domain.repository.ecommerce

import com.abood.ecommerce.domain.model.cart.Cart

interface CartRepository {
    suspend fun getCart(): Result<Cart>

    suspend fun addToCart(productId: String, quantity: Int): String
    suspend fun removeFromCart(productId: String): String
    suspend fun fetchCart()
}
