package com.abood.ecommerce.domain.usecase.ecommerce.order

import com.abood.ecommerce.domain.model.order.Order
import com.abood.ecommerce.domain.repository.ecommerce.OrdersRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class CreateOrderUseCase @Inject constructor(
    private val repository: OrdersRepository,
    private val appUseCase: AppUseCase,
) {
    suspend operator fun invoke(): Result<Order> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return token?.let { repository.createOrder(it) }!!
    }
}


