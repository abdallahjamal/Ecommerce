package com.abood.ecommerce.domain.usecase

import com.abood.ecommerce.domain.usecase.auth.GetProfileUseCase
import com.abood.ecommerce.domain.usecase.auth.LoginUseCase
import com.abood.ecommerce.domain.usecase.auth.RegisterUseCase
import com.abood.ecommerce.domain.usecase.auth.UpdateProfileUseCase
import com.abood.ecommerce.domain.usecase.auth.UploadProfilePictureUseCase

data class AuthUseCase(
    val loginUseCase: LoginUseCase,
    val registerUseCase: RegisterUseCase,
    val getProfileUseCase: GetProfileUseCase,
    val updateProfileUseCase: UpdateProfileUseCase,
    val uploadProfilePictureUseCase: UploadProfilePictureUseCase
)
