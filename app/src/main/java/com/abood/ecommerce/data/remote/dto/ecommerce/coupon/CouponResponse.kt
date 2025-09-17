package com.abood.ecommerce.data.remote.dto.ecommerce.coupon

import kotlinx.serialization.Serializable


@Serializable
data class CouponResponse(
    val success: Boolean,
    val message: String,
    val data: CouponData? = null,
    val errors: Map<String, String>? = null
)