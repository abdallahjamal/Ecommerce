package com.abood.e_commerce.presentation.screens.auth.data.domain

data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String?
)