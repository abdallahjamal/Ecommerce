package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.domain.repository.ecommerce.PaymentRepository
import javax.inject.Inject

class PaymentRepositoryImpl @Inject constructor(
    private val api: ApiService,
) : PaymentRepository {
    override suspend fun processPayment(orderId: String,token: String): Result<String> {
        return runCatching {
            val response = api.processPayment("Bearer $token",orderId)
            if (response.success) {
                response.data.payment_url
            } else {
                throw Exception(response.message)
            }
        }
    }
}
