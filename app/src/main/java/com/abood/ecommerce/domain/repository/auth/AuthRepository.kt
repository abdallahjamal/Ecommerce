package com.abood.ecommerce.domain.repository.auth

import com.abood.ecommerce.data.remote.dto.auth.login.LoginRequestDto
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileUpdateRequestDto
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterRequestDto
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.Token
import com.abood.ecommerce.domain.model.User
import java.io.File

interface AuthRepository {
    suspend fun login(request: LoginRequestDto): AuthResult<Token>
    suspend fun register(request: RegisterRequestDto): AuthResult<User>
    suspend fun getProfile(token: String): AuthResult<User>
    suspend fun updateProfile(token: String, request: ProfileUpdateRequestDto): AuthResult<User>
    suspend fun updateProfilePicture(token: String, file: File): AuthResult<User>

}
