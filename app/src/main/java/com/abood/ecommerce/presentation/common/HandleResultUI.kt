package com.abood.ecommerce.presentation.common

import androidx.compose.runtime.Composable

@Composable
fun <T> HandleResultUI(
    state: UiState<T>,
    loadingContent: @Composable () -> Unit,
    errorContent: @Composable (Throwable) -> Unit,
    successContent: @Composable (T) -> Unit
) {
    when (state) {
        is UiState.Loading -> loadingContent()
        is UiState.Success -> successContent(state.data)
        is UiState.Error -> errorContent(state.throwable)
        UiState.Idle -> TODO()
    }
}