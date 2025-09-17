package com.abood.ecommerce.data.repository.auth

import com.abood.ecommerce.data.remote.api.AuthApi
import com.abood.ecommerce.data.remote.dto.auth.login.LoginRequestDto
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileUpdateRequestDto
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterRequestDto
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.Token
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.auth.AuthRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

class AuthRepositoryImpl  @Inject constructor(
    private val api: AuthApi,
) : AuthRepository {

    override suspend fun login(request: LoginRequestDto): AuthResult<Token> {
        return try {
            val response = api.login(request)
            AuthResult.Success(response.data.data.toDomain())
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Login failed")
        }
    }

    override suspend fun register(request: RegisterRequestDto): AuthResult<User> {
        return try {
            val response = api.register(request)
            if (response.success) {
                AuthResult.Success(response.data?.data?.toDomain() ?: throw Exception("User is null"))
            } else {
                val errorMessage = buildErrorString(response.errors)
                AuthResult.Error(errorMessage)
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Register failed")
        }
    }


    override suspend fun getProfile(token: String): AuthResult<User> {
        return try {
            val response = api.getMyProfile("Bearer $token")
            if (response.success) {
                AuthResult.Success(response.data.data.toDomain())
            } else {
                AuthResult.Error(response.message)
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Profile fetch failed")
        }
    }

    override suspend fun updateProfile(
        token: String,
        request: ProfileUpdateRequestDto
    ): AuthResult<User> {
        return try {
            val response = api.updateProfile("Bearer $token", request)
            if (response.success) {
                AuthResult.Success(response.data.data.toDomain())
            } else {
                AuthResult.Error(response.message)
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Profile update failed")
        }
    }

    override suspend fun updateProfilePicture(
        token: String,
        file: File,
    ): AuthResult<User> {
        return try {
            val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("profile_pic", file.name, requestFile)

            val response = api.updateProfilePicture("Bearer $token", body)
            if (response.success) {
                AuthResult.Success(response.data.data.toDomain())
            } else {
                AuthResult.Error(response.message)
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Profile picture update failed")
        }
    }


    // 🛠️ Helper
    private fun buildErrorString(errors: Map<String, List<String>>?): String {
        return errors?.values?.flatten()?.joinToString("\n") ?: "Unknown validation error"
    }

}