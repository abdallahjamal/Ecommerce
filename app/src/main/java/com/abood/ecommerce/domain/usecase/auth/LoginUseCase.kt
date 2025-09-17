package com.abood.ecommerce.domain.usecase.auth

import com.abood.ecommerce.data.remote.dto.auth.login.LoginRequestDto
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.Token
import com.abood.ecommerce.domain.repository.auth.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(request : LoginRequestDto): AuthResult<Token> {
        return repository.login(request)
    }
}