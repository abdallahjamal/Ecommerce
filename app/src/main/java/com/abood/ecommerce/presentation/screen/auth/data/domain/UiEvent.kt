package com.abood.ecommerce.presentation.screen.auth.data.domain

sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
    data class NavigateToEmailVerification(val email: String) : UiEvent()
}
