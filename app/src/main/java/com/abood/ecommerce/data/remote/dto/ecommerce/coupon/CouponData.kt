package com.abood.ecommerce.data.remote.dto.ecommerce.coupon

import kotlinx.serialization.Serializable


@Serializable
data class CouponData(
    val detail: String,
    val discount: Double
)