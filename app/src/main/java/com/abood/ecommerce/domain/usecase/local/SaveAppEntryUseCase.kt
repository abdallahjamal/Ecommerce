package com.abood.ecommerce.domain.usecase.local

import com.abood.ecommerce.domain.repository.manger.LocalUserManger

class SaveAppEntryUseCase(
    private val localUserManger: LocalUserManger,
) {
    suspend operator fun invoke() {
        localUserManger.saveAppEntry()
    }
}