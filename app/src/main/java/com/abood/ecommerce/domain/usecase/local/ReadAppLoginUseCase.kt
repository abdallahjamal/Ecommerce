package com.abood.ecommerce.domain.usecase.local

import android.util.Log
import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import kotlinx.coroutines.flow.Flow

class ReadAppLoginUseCase (
    private val localUserManger: LocalUserManger,
) {
    operator fun invoke(): Flow<Boolean> {
        Log.d("TAG TEST ReadAppLogin", "ReadAppLogin invoke")
        return localUserManger.readAppLogin()
    }
}