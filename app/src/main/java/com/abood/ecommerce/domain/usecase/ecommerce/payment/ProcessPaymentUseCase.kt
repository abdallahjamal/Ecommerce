package com.abood.ecommerce.domain.usecase.ecommerce.payment

import com.abood.ecommerce.domain.repository.ecommerce.PaymentRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class ProcessPaymentUseCase @Inject constructor(
    private val repository: PaymentRepository,
    private val appUseCase: AppUseCase,
) {
    suspend operator fun invoke(orderId: String): Result<String> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return token?.let { repository.processPayment(orderId,token =  token) }!!

    }
}
