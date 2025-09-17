package com.abood.ecommerce.data.remote.dto.ecommerce.payment

import kotlinx.serialization.Serializable

@Serializable
data class PaymentResponse(
    val success: Boolean,
    val message: String,
    val data: PaymentData
)