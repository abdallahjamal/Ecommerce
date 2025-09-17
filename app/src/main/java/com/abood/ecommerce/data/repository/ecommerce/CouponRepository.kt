package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.coupon.Coupon
import javax.inject.Inject

class CouponRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun applyCoupon(code: String): Result<Coupon> {
        return runCatching {
            val response = api.applyCoupon(mapOf("code" to code))
            if (response.success && response.data != null) {
                response.data.toDomain()
            } else {
                throw Exception(response.errors?.get("detail") ?: "Invalid coupon")
            }
        }
    }
}
