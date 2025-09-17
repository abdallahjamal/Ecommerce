package com.abood.ecommerce.domain.model.cart

import com.abood.ecommerce.domain.model.product.Product
import com.google.gson.annotations.SerializedName


data class CartItem(
    val product: Product,
    val quantity: Int,
    val totalPrice: String
)
