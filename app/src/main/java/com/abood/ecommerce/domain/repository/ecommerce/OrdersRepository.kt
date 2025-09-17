package com.abood.ecommerce.domain.repository.ecommerce

import com.abood.ecommerce.domain.model.order.Order

interface OrdersRepository {
    suspend fun getOrders(token: String): Result<List<Order>>
    suspend fun getOrderById(orderId: String,token: String): Result<Order>
    suspend fun createOrder(token: String): Result<Order>
}
