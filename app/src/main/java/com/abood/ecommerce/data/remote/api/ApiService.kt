package com.abood.ecommerce.data.remote.api


import com.abood.ecommerce.data.remote.dto.ecommerce.ApiResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.AddToCartRequest
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.CartResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.category.CategoryDto
import com.abood.ecommerce.data.remote.dto.ecommerce.coupon.CouponResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.order.CreateOrderResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.order.OrderResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.order.OrdersResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.payment.PaymentResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.product.ProductDto
import com.abood.ecommerce.data.remote.dto.ecommerce.review.CreateReviewRequest
import com.abood.ecommerce.data.remote.dto.ecommerce.review.CreateReviewResponse
import com.abood.ecommerce.data.remote.dto.ecommerce.review.ReviewsResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {


    @GET("api/v1/products/")
    suspend fun getProducts(
        @Query("page") page: Int = 1,
    ): ApiResponse<List<ProductDto>>

    @GET("api/v1/categories/")
    suspend fun getCategories(): ApiResponse<List<CategoryDto>>


    @POST("api/v1/cart/{product_id}/add/")
    suspend fun addToCart(
        @Path("product_id") productId: String,
        @Body body: AddToCartRequest,
    ): CartResponse


    @DELETE("api/v1/cart/{product_id}/remove/")
    suspend fun removeCart(
        @Path("product_id") productId: String,
    ): CartResponse


    @GET("api/v1/cart")
    suspend fun getCart(): CartResponse


    @POST("api/v1/coupon/apply-coupon/")
    suspend fun applyCoupon(
        @Body body: Map<String, String>,
    ): CouponResponse


    @GET("api/v1/orders/")
    suspend fun getOrders(
        @Header("Authorization") token: String
    ): OrdersResponse

    @GET("api/v1/orders/{id}/")
    suspend fun getOrderById(
        @Path("id") orderId: String,
        @Header("Authorization") token: String
    ): OrderResponse

    @POST("api/v1/orders/")
    suspend fun createOrder(
        @Header("Authorization") token: String
    ): CreateOrderResponse

    @POST("payment/process/{order_id}/")
    suspend fun processPayment(
        @Header("Authorization") token: String,
        @Path("order_id") orderId: String
    ): PaymentResponse


    @GET("api/v1/products/{slug}/reviews/")
    suspend fun getReviews(
        @Path("slug") slug: String,
        @Header("Authorization") token: String
    ): ReviewsResponse

    @POST("api/v1/products/{slug}/reviews/")
    suspend fun addReview(
        @Path("slug") slug: String,
        @Header("Authorization") token: String,
        @Body request: CreateReviewRequest
    ): CreateReviewResponse

}
