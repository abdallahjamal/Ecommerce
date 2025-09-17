package com.abood.ecommerce.data.remote.dto.ecommerce.payment

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable


@Serializable
data class PaymentData(
    val payment_url: String
)