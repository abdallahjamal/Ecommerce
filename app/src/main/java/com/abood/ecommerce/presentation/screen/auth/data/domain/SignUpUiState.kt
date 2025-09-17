package com.abood.e_commerce.presentation.screens.auth.data.domain

data class SignUpUiState(
    val username: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
)

