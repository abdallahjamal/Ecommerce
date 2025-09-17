package com.abood.ecommerce.domain.usecase.ecommerce.cart

import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(productId: String, quantity: Int): String {
        return repository.addToCart(productId, quantity)
    }
}
