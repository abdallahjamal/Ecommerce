package com.abood.ecommerce.domain.usecase.ecommerce.coupon

import com.abood.ecommerce.data.repository.ecommerce.CouponRepository
import com.abood.ecommerce.domain.model.coupon.Coupon
import javax.inject.Inject

class ApplyCouponUseCase @Inject constructor(
    private val repository: CouponRepository
) {
    suspend operator fun invoke(code: String): Result<Coupon> {
        return repository.applyCoupon(code)
    }
}
