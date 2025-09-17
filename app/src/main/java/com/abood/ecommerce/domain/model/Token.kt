package com.abood.ecommerce.domain.model

data class Token(
    val access: String,
    val refresh: String
)