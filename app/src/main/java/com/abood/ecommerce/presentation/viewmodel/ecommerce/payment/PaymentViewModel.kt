package com.abood.ecommerce.presentation.viewmodel.ecommerce.payment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val ecommerceUseCase: EcommerceUseCase,
) : ViewModel() {

    private val _paymentUrl = MutableStateFlow<String?>(null)
    val paymentUrl: StateFlow<String?> = _paymentUrl

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun startPayment(orderId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            ecommerceUseCase.processPaymentUseCase(orderId)
                .onSuccess { url ->
                    _paymentUrl.value = url
                }
                .onFailure { e ->
                    _error.value = e.message
                }
            _isLoading.value = false
        }
    }
}
