package com.abood.ecommerce.domain.model.cart

import com.abood.ecommerce.domain.model.coupon.Coupon

data class Cart(
    val items: List<CartItem>,
    val coupon: Coupon?,
    val totalPrice: TotalPrice
)
