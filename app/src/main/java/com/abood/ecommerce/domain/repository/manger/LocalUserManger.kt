package com.abood.ecommerce.domain.repository.manger

import com.abood.ecommerce.domain.model.User
import kotlinx.coroutines.flow.Flow

interface LocalUserManger {

    suspend fun saveAppEntry()

    fun readAppEntry(): Flow<Boolean>


    suspend fun saveAppLogin(isLogin: Boolean)

    fun readAppLogin(): Flow<Boolean>


    suspend fun saveAuthToken(token: String)

    fun readAuthToken(): Flow<String?>


    suspend fun saveAuthUser(user: User)

    fun readAuthUser(): Flow<User?>

}