package com.abood.ecommerce.di

import android.content.Context
import com.abood.e_commerce.data.datastore.SessionCookieJar
import com.abood.e_commerce.data.datastore.SessionManager
import com.abood.ecommerce.data.network.ConnectivityObserverImpl
import com.abood.ecommerce.data.remote.api.AuthApi
import com.abood.ecommerce.domain.network.ConnectivityObserver
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.CookieJar
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "http://10.0.2.2:8000/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    // -------------------------------
    // OkHttpClient العادي بدون كوكيز
    // -------------------------------
    @Provides
    @Singleton
    @Named("default")
    fun provideDefaultHttpClient(): OkHttpClient =
        OkHttpClient.Builder().build()

    // -------------------------------------------
    // OkHttpClient مع CookieJar + Logging + Timeout
    // -------------------------------------------
    @Provides
    @Singleton
    @Named("withCookies")
    fun provideHttpClientWithCookies(sessionCookieJar: CookieJar): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .cookieJar(sessionCookieJar)
            .addInterceptor(logging)
            .connectTimeout(7, TimeUnit.SECONDS)
            .readTimeout(7, TimeUnit.SECONDS)
            .writeTimeout(7, TimeUnit.SECONDS)
            .build()
    }

    // -------------------------------
    // Retrofit
    // -------------------------------
    @Provides
    @Singleton
    fun provideRetrofit(@Named("withCookies") client: OkHttpClient): Retrofit {
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory(contentType))
            .client(client)
            .build()
    }

    // -------------------------------
    // APIs
    // -------------------------------
    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)


    // -------------------------------
    // SessionManager
    // -------------------------------
    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager =
        SessionManager(context)

    // -------------------------------
    // CookieJar
    // -------------------------------
    @Provides
    @Singleton
    fun provideSessionCookieJar(sessionManager: SessionManager): CookieJar =
        SessionCookieJar(sessionManager)


    @Provides
    @Singleton
    fun provideConnectivityObserver(
        @ApplicationContext context: Context
    ): ConnectivityObserver = ConnectivityObserverImpl(context)
}
