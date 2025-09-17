package com.abood.ecommerce.domain.usecase.local

import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReadAuthTokenUseCase @Inject constructor(
    private val localUserManger: LocalUserManger
) {
    operator fun invoke(): Flow<String?> {
        return localUserManger.readAuthToken()
    }
}