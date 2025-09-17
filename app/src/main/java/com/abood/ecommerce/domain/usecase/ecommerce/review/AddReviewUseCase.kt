package com.abood.ecommerce.domain.usecase.ecommerce.review

import com.abood.ecommerce.domain.model.review.Review
import com.abood.ecommerce.domain.repository.ecommerce.ReviewsRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class AddReviewUseCase @Inject constructor(
    private val repository: ReviewsRepository,
    private val appUseCase: AppUseCase
) {
    suspend operator fun invoke(productSlug: String, rating: Int, comment: String): Result<Review> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return token?.let { repository.addReview(productSlug, it, rating, comment) }
            ?: Result.failure(Exception("Unauthorized"))
    }
}