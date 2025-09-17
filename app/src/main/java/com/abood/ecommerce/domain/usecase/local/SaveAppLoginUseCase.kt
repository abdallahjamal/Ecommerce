package com.abood.ecommerce.domain.usecase.local

import android.util.Log
import com.abood.ecommerce.domain.repository.manger.LocalUserManger

class SaveAppLoginUseCase (
    private val localUserManger:
    LocalUserManger,
) {
    suspend operator fun invoke(boolean: Boolean){
        Log.d("TAG TEST SaveAppLogin","SaveAppLogin invoke $boolean")
        localUserManger.saveAppLogin(boolean)
    }
}