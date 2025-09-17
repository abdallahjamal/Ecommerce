package com.abood.ecommerce.domain.usecase.auth

import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.auth.AuthRepository
import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAuthTokenUseCase
import kotlinx.coroutines.flow.firstOrNull
import java.io.File
import javax.inject.Inject

class UploadProfilePictureUseCase(
    private val repository: AuthRepository,
    private val appUseCase: AppUseCase
) {
    suspend operator fun invoke(file: File): AuthResult<User> {
        val token = appUseCase.readAuthTokenUseCase().firstOrNull()
        return if (token.isNullOrEmpty()) {
            AuthResult.Error("Token not found")
        } else {
            repository.updateProfilePicture(token, file)
        }
    }
}
