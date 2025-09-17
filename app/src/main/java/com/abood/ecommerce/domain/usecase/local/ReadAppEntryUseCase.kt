package com.abood.ecommerce.domain.usecase.local

import com.abood.ecommerce.domain.repository.manger.LocalUserManger

class ReadAppEntryUseCase(
    private val localUserManger: LocalUserManger,
) {
    operator fun invoke() = localUserManger.readAppEntry()
}