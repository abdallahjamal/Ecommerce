package com.abood.ecommerce.presentation.viewmodel.ecommerce.order

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.model.order.Order
import com.abood.ecommerce.domain.usecase.OrdersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class OrdersUiState(
    val isLoading: Boolean = false,
    val orders: List<Order> = emptyList(),
    val selectedOrder: Order? = null,
    val error: String? = null,
)


@HiltViewModel
class OrdersViewModel @Inject constructor(
    private val ordersUseCase: OrdersUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrdersUiState())
    val uiState: StateFlow<OrdersUiState> = _uiState.asStateFlow()

    /**
     * تحميل كل الطلبات
     */

    init {
        loadOrders()
    }

    fun loadOrders() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = ordersUseCase.getOrdersUseCase()
            result.onSuccess { orders ->
                _uiState.update { it.copy(isLoading = false, orders = orders) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /**
     * تحميل طلب واحد بالتفصيل
     */
    fun loadOrderById(orderId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = ordersUseCase.getOrderByIdUseCase(orderId)
            result.onSuccess { order ->
                _uiState.update { it.copy(isLoading = false, selectedOrder = order) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /**
     * إنشاء طلب جديد
     */
    fun createOrder() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = ordersUseCase.createOrderUseCase()
            result.onSuccess { newOrder ->

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        orders = it.orders + newOrder,
                        selectedOrder = newOrder
                    )
                }
            }.onFailure { e ->
                Log.d("TAG", e.message.toString())
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
