package com.abood.ecommerce.domain.model

data class User(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val profilePic: String?
)