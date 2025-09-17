package com.abood.ecommerce.domain.usecase

import com.abood.ecommerce.domain.usecase.local.ReadAppEntryUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAppLoginUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAppUserUseCase
import com.abood.ecommerce.domain.usecase.local.ReadAuthTokenUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppEntryUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppLoginUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAppUserUseCase
import com.abood.ecommerce.domain.usecase.local.SaveAuthTokenUseCase

data class AppUseCase(
    val readAppEntry: ReadAppEntryUseCase,
    val readAppLoginUseCase: ReadAppLoginUseCase,
    val readAppUserUseCase: ReadAppUserUseCase,
    val readAuthTokenUseCase: ReadAuthTokenUseCase,
    val saveAppEntry: SaveAppEntryUseCase,
    val saveAppLoginUseCase: SaveAppLoginUseCase,
    val saveAppUserUseCase: SaveAppUserUseCase,
    val saveAuthTokenUseCase: SaveAuthTokenUseCase
    )