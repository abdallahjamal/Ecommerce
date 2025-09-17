package com.abood.ecommerce.domain.usecase.local

import android.util.Log
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.manger.LocalUserManger

class SaveAppUserUseCase(
    private val localUserManger: LocalUserManger,
) {
    suspend operator fun invoke(user: User) {
        Log.d("TAG TEST SaveAppUser", "Saving user: $user")
        localUserManger.saveAuthUser(user)
    }
}
