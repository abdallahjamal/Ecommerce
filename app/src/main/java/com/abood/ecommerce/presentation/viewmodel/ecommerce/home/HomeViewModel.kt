package com.abood.ecommerce.presentation.viewmodel.ecommerce.home

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.network.ConnectivityObserver
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import com.abood.ecommerce.presentation.common.HomeUiState
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeUseCase: EcommerceUseCase,
    connectivityObserver: ConnectivityObserver,
    app: Application
) : BaseViewModel(connectivityObserver, app) {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        if (hasInternetConnection()) {
            fetchCategoriesAndProducts()
        } else {
            setNoInternetError()
        }

        viewModelScope.launch {
            isConnected.collect { connected ->
                if (connected) {
                    fetchCategoriesAndProducts()
                } else {
                    setNoInternetError()
                }
            }
        }
    }

    private fun fetchCategoriesAndProducts() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(productsState = UiState.Loading, categories = UiState.Loading)
            }

            val categoriesResult = runCatching { homeUseCase.getCategoriesUseCase() }
            val productsResult = runCatching { homeUseCase.getProductsUseCase() }

            categoriesResult.fold(
                onSuccess = { categories ->
                    _uiState.update { it.copy(categories = UiState.Success(categories)) }
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(categories = UiState.Error(throwable)) }
                }
            )

            productsResult.fold(
                onSuccess = { products ->
                    _uiState.update { it.copy(productsState = UiState.Success(products)) }
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(productsState = UiState.Error(throwable)) }
                }
            )

        }
    }

    private fun setNoInternetError() {
        _uiState.update {
            it.copy(
                productsState = UiState.Error(Exception("No internet connection")),
                categories = UiState.Error(Exception("No internet connection"))
            )
        }
    }
}