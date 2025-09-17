package com.abood.ecommerce.domain.usecase.ecommerce.cart

import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import javax.inject.Inject

class RemoveCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(productId: String): String {
        return repository.removeFromCart(productId)
    }
}
