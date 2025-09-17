package com.abood.ecommerce.domain.repository.ecommerce

interface PaymentRepository {
    suspend fun processPayment(orderId: String,token: String): Result<String>
}
