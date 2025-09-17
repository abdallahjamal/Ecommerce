package com.abood.ecommerce.domain.usecase.local

import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import javax.inject.Inject

class SaveAuthTokenUseCase @Inject constructor(
    private val localUserManger: LocalUserManger
) {
    suspend operator fun invoke(token: String) {
        localUserManger.saveAuthToken(token)
    }
}