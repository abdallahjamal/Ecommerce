package com.abood.ecommerce.domain.usecase

import com.abood.ecommerce.domain.usecase.ecommerce.order.CreateOrderUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.GetOrderByIdUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.GetOrdersUseCase

data class OrdersUseCase(
    val getOrdersUseCase: GetOrdersUseCase,
    val getOrderByIdUseCase: GetOrderByIdUseCase,
    val createOrderUseCase: CreateOrderUseCase
)
