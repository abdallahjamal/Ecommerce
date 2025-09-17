package com.abood.ecommerce.domain.usecase.auth

import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.auth.AuthRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import kotlinx.coroutines.flow.firstOrNull


class GetProfileUseCase(
    private val repository: AuthRepository,
    private val appUseCase: AppUseCase,
) {
    suspend operator fun invoke(token: String): AuthResult<User> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return if (token.isNullOrEmpty()) {
            AuthResult.Error("Token not found")
        } else {
            return repository.getProfile(token)

        }
    }
}