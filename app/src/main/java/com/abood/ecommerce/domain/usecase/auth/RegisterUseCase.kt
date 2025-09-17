package com.abood.ecommerce.domain.usecase.auth

import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterRequestDto
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.auth.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(request: RegisterRequestDto): AuthResult<User> {
        return repository.register(request)
    }
}