package com.abood.ecommerce.domain.usecase

import com.abood.ecommerce.domain.usecase.ecommerce.cart.AddToCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.cart.GetCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.cart.RemoveCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.coupon.ApplyCouponUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.home.GetCategoriesUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.home.GetProductsUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.GetOrdersUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.payment.ProcessPaymentUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.review.AddReviewUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.review.GetReviewsUseCase

data class EcommerceUseCase (
    val getCategoriesUseCase: GetCategoriesUseCase,
    val getProductsUseCase: GetProductsUseCase,
    val getCartUseCase: GetCartUseCase,
    val addToCartUseCase: AddToCartUseCase,
    val removeCartUseCase: RemoveCartUseCase,
    val applyCouponUseCase: ApplyCouponUseCase,
    val processPaymentUseCase: ProcessPaymentUseCase,
    val getReviewsUseCase: GetReviewsUseCase,
    val addReviewUseCase: AddReviewUseCase
)