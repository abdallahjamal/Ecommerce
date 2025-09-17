package com.abood.ecommerce.data.remote.api


import com.abood.ecommerce.data.remote.dto.auth.login.LoginRequestDto
import com.abood.ecommerce.data.remote.dto.auth.login.LoginResponseDto
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileResponseDto
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileUpdateRequestDto
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileUpdateResponseDto
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterDataWrapper
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterRequestDto
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterResponseDto
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part



interface AuthApi {

    @POST("auth/token/create/")
    suspend fun login(@Body request: LoginRequestDto): LoginResponseDto

    @POST("auth/register/")
    suspend fun register(@Body request: RegisterRequestDto): RegisterResponseDto


    @GET("auth/me/")
    suspend fun getMyProfile(@Header("Authorization") token: String): ProfileResponseDto

    @PATCH("auth/me/")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body request: ProfileUpdateRequestDto
    ): ProfileResponseDto

    @PATCH("auth/me/")
    @Multipart
    suspend fun updateProfilePicture(
        @Header("Authorization") token: String,
        @Part file: MultipartBody.Part
    ): ProfileResponseDto



}