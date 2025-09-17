package com.abood.ecommerce.di

import com.abood.ecommerce.data.repository.auth.AuthRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.CartRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.CategoryRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.OrdersRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.PaymentRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.ProductRepositoryImpl
import com.abood.ecommerce.data.repository.ecommerce.ReviewsRepositoryImpl
import com.abood.ecommerce.domain.repository.auth.AuthRepository
import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import com.abood.ecommerce.domain.repository.ecommerce.CategoryRepository
import com.abood.ecommerce.domain.repository.ecommerce.OrdersRepository
import com.abood.ecommerce.domain.repository.ecommerce.PaymentRepository
import com.abood.ecommerce.domain.repository.ecommerce.ProductRepository
import com.abood.ecommerce.domain.repository.ecommerce.ReviewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository


    @Binds
    abstract fun bindCategoryRepository(
       categoryRepositoryImpl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository


    @Binds
    abstract fun bindCartRepository(
        cartRepositoryImpl: CartRepositoryImpl
    ): CartRepository


    @Binds
    abstract fun bindOrdersRepository(
        ordersRepositoryImpl: OrdersRepositoryImpl
    ): OrdersRepository


    @Binds
    abstract fun bindPaymentRepository(
        paymentRepositoryImpl: PaymentRepositoryImpl
    ): PaymentRepository



    @Binds
    abstract fun bindReviewRepository(
       reviewsRepositoryImpl: ReviewsRepositoryImpl
    ): ReviewsRepository

}
