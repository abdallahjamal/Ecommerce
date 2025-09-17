package com.abood.ecommerce.domain.usecase.ecommerce.cart

import com.abood.ecommerce.domain.model.cart.Cart
import com.abood.ecommerce.domain.model.cart.CartItem
import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import javax.inject.Inject

class GetCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke():  Result<Cart>  {
        return repository.getCart()
    }
}