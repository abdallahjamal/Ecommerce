package com.abood.ecommerce.di

import android.app.Application
import android.content.Context
import com.abood.ecommerce.data.datastore.DataStoreManager
import com.abood.ecommerce.data.datastore.PreferencesManagerImpl
import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.repository.ecommerce.CouponRepository
import com.abood.ecommerce.domain.repository.auth.AuthRepository
import com.abood.ecommerce.domain.repository.ecommerce.CartRepository
import com.abood.ecommerce.domain.repository.ecommerce.CategoryRepository
import com.abood.ecommerce.domain.repository.ecommerce.OrdersRepository
import com.abood.ecommerce.domain.repository.ecommerce.PaymentRepository
import com.abood.ecommerce.domain.repository.ecommerce.ProductRepository
import com.abood.ecommerce.domain.repository.ecommerce.ReviewsRepository
import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.domain.usecase.AuthUseCase
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import com.abood.ecommerce.domain.usecase.OrdersUseCase
import com.abood.ecommerce.domain.usecase.auth.GetProfileUseCase
import com.abood.ecommerce.domain.usecase.auth.LoginUseCase
import com.abood.ecommerce.domain.usecase.auth.RegisterUseCase
import com.abood.ecommerce.domain.usecase.auth.UpdateProfileUseCase
import com.abood.ecommerce.domain.usecase.auth.UploadProfilePictureUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.cart.AddToCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.cart.GetCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.cart.RemoveCartUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.coupon.ApplyCouponUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.home.GetCategoriesUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.home.GetProductsUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.CreateOrderUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.GetOrderByIdUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.order.GetOrdersUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.payment.ProcessPaymentUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.review.AddReviewUseCase
import com.abood.ecommerce.domain.usecase.ecommerce.review.GetReviewsUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAppEntryUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAppLoginUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAppUserUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAuthTokenUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppEntryUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppLoginUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppUserUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAuthTokenUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideDataStoreManager(@ApplicationContext context: Context): DataStoreManager {
        return DataStoreManager(context)
    }

    @Provides
    @Singleton
    fun provideLocalUserManger(
        application: Application,
    )
            : LocalUserManger =
        PreferencesManagerImpl(application)


    @Provides
    @Singleton
    fun provideAppUseCases(repository: LocalUserManger) = AppUseCase(
        saveAppEntry = SaveAppEntryUseCase(repository),
        saveAppLoginUseCase = SaveAppLoginUseCase(repository),
        saveAppUserUseCase = SaveAppUserUseCase(repository),
        saveAuthTokenUseCase = SaveAuthTokenUseCase(repository),
        readAppEntry = ReadAppEntryUseCase(repository),
        readAppLoginUseCase = ReadAppLoginUseCase(repository),
        readAppUserUseCase = ReadAppUserUseCase(repository),
        readAuthTokenUseCase = ReadAuthTokenUseCase(repository)
    )


    @Provides
    @Singleton
    fun provideAuthUseCases(
        repository: AuthRepository,
        appUseCase: AppUseCase,
    ) = AuthUseCase(
        loginUseCase = LoginUseCase(repository),
        registerUseCase = RegisterUseCase(repository),
        getProfileUseCase = GetProfileUseCase(repository, appUseCase),
        updateProfileUseCase = UpdateProfileUseCase(repository, appUseCase),
        uploadProfilePictureUseCase = UploadProfilePictureUseCase(repository, appUseCase)
    )

    @Provides
    @Singleton
    fun provideHomeUseCases(
        categoryRepository: CategoryRepository,
        productRepository: ProductRepository,
        cartRepository: CartRepository,
        repository: CouponRepository,
        paymentRepository: PaymentRepository,
        reviewsRepository: ReviewsRepository,
        appUseCase: AppUseCase,
    ) =
        EcommerceUseCase(
            getProductsUseCase = GetProductsUseCase(productRepository),
            getCategoriesUseCase = GetCategoriesUseCase(categoryRepository),
            getCartUseCase = GetCartUseCase(cartRepository),
            addToCartUseCase = AddToCartUseCase(cartRepository),
            removeCartUseCase = RemoveCartUseCase(cartRepository),
            applyCouponUseCase = ApplyCouponUseCase(repository),
            processPaymentUseCase = ProcessPaymentUseCase(paymentRepository, appUseCase),
            getReviewsUseCase = GetReviewsUseCase(reviewsRepository, appUseCase),
            addReviewUseCase = AddReviewUseCase(reviewsRepository, appUseCase)
        )


    @Provides
    @Singleton
    fun provideOrdersUseCases(
        ordersRepository: OrdersRepository,
        appUseCase: AppUseCase,

        ) = OrdersUseCase(
        getOrdersUseCase = GetOrdersUseCase(repository = ordersRepository, appUseCase),
        getOrderByIdUseCase = GetOrderByIdUseCase(repository = ordersRepository, appUseCase),
        createOrderUseCase = CreateOrderUseCase(repository = ordersRepository, appUseCase),
    )

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}