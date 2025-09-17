package com.abood.ecommerce.presentation.viewmodel.ecommerce.cart

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.model.cart.CartItem
import com.abood.ecommerce.domain.network.ConnectivityObserver
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import com.abood.ecommerce.presentation.common.CartUiState
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CartViewModel @Inject constructor(
    private val ecommerceUseCase: EcommerceUseCase,
    connectivityObserver: ConnectivityObserver,
    app: Application,
) : BaseViewModel(connectivityObserver, app) {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()

    init {
        if (hasInternetConnection()) fetchCart()
        else setNoInternetError()

        viewModelScope.launch {
            isConnected.collect { connected ->
                if (connected) fetchCart()
                else setNoInternetError()
            }
        }
    }

    fun fetchCart() {
        viewModelScope.launch {
            val result = ecommerceUseCase.getCartUseCase()
            result
                .onSuccess { cart ->
                    _uiState.value = _uiState.value.copy(cartState = UiState.Success(cart))
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        cartState = UiState.Error(error)
                    )
                }
        }
    }



    fun addToCart(productId: String, quantity: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(addToCartState = UiState.Loading) }

            runCatching { ecommerceUseCase.addToCartUseCase(productId, quantity) }.fold(
                onSuccess = { message ->
                    _uiState.update { it.copy(addToCartState = UiState.Success(message)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(message))
                    fetchCart()
                    onSuccess()
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(addToCartState = UiState.Error(throwable)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }

    fun removeFromCart(productId: String) {
        viewModelScope.launch {
            runCatching { ecommerceUseCase.removeCartUseCase(productId) }.fold(
                onSuccess = {
                    _eventFlow.emit(UiEvent.ShowSnackbar("تمت إزالة المنتج"))
                    fetchCart()
                },
                onFailure = { throwable ->
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }

    fun applyCoupon(code: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(applyCouponState = UiState.Loading) }
            ecommerceUseCase.applyCouponUseCase(code).fold(
                onSuccess = { coupon ->
                    _uiState.update { it.copy(applyCouponState = UiState.Success(coupon)) }
                    fetchCart()
                    _eventFlow.emit(UiEvent.ShowSnackbar("تم تطبيق الكوبون بنجاح"))
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(applyCouponState = UiState.Error(throwable)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }


    private fun setNoInternetError() {
        _uiState.update { it.copy(cartState = UiState.Error(Exception("No Internet Connection"))) }
    }
}



//    fun fetchCart() {
//        viewModelScope.launch {
//            _uiState.update { it.copy(cartItemsState = UiState.Loading) }
//
//            runCatching { ecommerceUseCase.getCartUseCase() }.fold(
//                onSuccess = { cartItems ->
//                    _uiState.update { it.copy(cartItemsState = UiState.Success(cartItems)) }
//                },
//                onFailure = { throwable ->
//                    _uiState.update { it.copy(cartItemsState = UiState.Error(throwable)) }
//                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
//                }
//            )
//        }
//    }