package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.dto.ecommerce.review.CreateReviewRequest
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.review.Review
import com.abood.ecommerce.domain.repository.ecommerce.ReviewsRepository
import javax.inject.Inject

class ReviewsRepositoryImpl @Inject constructor(
    private val api: ApiService
) : ReviewsRepository {

    override suspend fun getReviews(productSlug: String, token: String): Result<List<Review>> {
        return try {
            val response = api.getReviews(slug = productSlug,token = "Bearer $token")
            if (response.success) {
                Result.success(response.data.map { it.toDomain() })
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addReview(productSlug: String, token: String, rating: Int, comment: String): Result<Review> {
        return try {
            val response = api.addReview(
                token = "Bearer $token",
                slug = productSlug,
                request = CreateReviewRequest(rating, comment)
            )
            if (response.success && response.data != null) {
                Result.success(response.data.toDomain())
            } else {
                Result.failure(Exception(response.errors?.values?.flatten()?.firstOrNull() ?: response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
