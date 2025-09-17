package com.abood.ecommerce.domain.repository.ecommerce


import com.abood.ecommerce.domain.model.review.Review


interface ReviewsRepository {
    suspend fun getReviews(productSlug: String, token: String): Result<List<Review>>
    suspend fun addReview(productSlug: String, token: String, rating: Int, comment: String): Result<Review>
}
