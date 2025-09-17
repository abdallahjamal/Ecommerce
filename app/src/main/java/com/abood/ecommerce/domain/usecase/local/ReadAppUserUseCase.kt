package com.abood.ecommerce.domain.usecase.local

import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import kotlinx.coroutines.flow.Flow

class ReadAppUserUseCase(
    private val localUserManger: LocalUserManger,
) {
    operator fun invoke(): Flow<User?> {
        return localUserManger.readAuthUser()
    }
}
