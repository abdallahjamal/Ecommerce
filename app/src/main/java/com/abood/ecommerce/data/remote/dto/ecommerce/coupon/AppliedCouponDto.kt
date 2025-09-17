package com.abood.ecommerce.data.remote.dto.ecommerce.coupon

import kotlinx.serialization.Serializable

@Serializable
data class AppliedCouponDto(
    val code: String,
    val discount: Int
)
