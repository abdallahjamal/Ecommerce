package com.abood.ecommerce.domain.usecase.ecommerce.review

import com.abood.ecommerce.domain.model.review.Review
import com.abood.ecommerce.domain.repository.ecommerce.ReviewsRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetReviewsUseCase @Inject constructor(
    private val repository: ReviewsRepository,
    private val appUseCase: AppUseCase,
) {
    suspend operator fun invoke(productSlug: String): Result<List<Review>> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return token?.let { repository.getReviews(productSlug, it) }
            ?: Result.failure(Exception("Unauthorized"))
    }
}