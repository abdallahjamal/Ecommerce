package com.abood.ecommerce.presentation.common

import com.abood.ecommerce.domain.model.cart.Cart
import com.abood.ecommerce.domain.model.cart.CartItem
import com.abood.ecommerce.domain.model.cart.TotalPrice
import com.abood.ecommerce.domain.model.coupon.Coupon

//data class CartUiState(
//    val isLoading: Boolean = false,
//    val cartItems: List<CartItem> = emptyList(),
//    val errorMessage: String? = null
//)

data class CartUiState(
    val cartState: UiState<Cart> = UiState.Loading,
    val addToCartState: UiState<String> = UiState.Idle,
    val applyCouponState: UiState<Coupon> = UiState.Success(Coupon("", 0.0)),
    )
