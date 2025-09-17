package com.abood.ecommerce.data.remote.dto.ecommerce.cart

import com.abood.ecommerce.data.remote.dto.ecommerce.coupon.AppliedCouponDto
import kotlinx.serialization.Serializable

@Serializable
data class CartDataWrapperDto(
    val message: String? = null,
    val items: List<CartItemDto>? = null,
    val coupon: AppliedCouponDto? = null,
    val total_price: TotalPriceDto? = null
)
