package com.abood.ecommerce.presentation.viewmodel.ecommerce.coupon

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.model.coupon.Coupon
import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.coupon.ApplyCouponUseCase
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.viewmodel.ecommerce.cart.CartViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class CouponUiState(
    val applyCouponState: UiState<Coupon> = UiState.Success(Coupon("", 0.0)),
)


@HiltViewModel
class CouponViewModel @Inject constructor(
    private val ecommerceUseCase: EcommerceUseCase,

) : ViewModel() {


    private val _uiState = MutableStateFlow(CouponUiState())
    val uiState: StateFlow<CouponUiState> = _uiState

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()

    fun applyCoupon(code: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(applyCouponState = UiState.Loading) }

            ecommerceUseCase.applyCouponUseCase(code).fold(
                onSuccess = { coupon ->
                    _uiState.update { it.copy(applyCouponState = UiState.Success(coupon)) }
                     ecommerceUseCase.getCartUseCase()
                    _eventFlow.emit(UiEvent.ShowSnackbar("تم تطبيق الكوبون بنجاح"))
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(applyCouponState = UiState.Error(throwable)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }
}

