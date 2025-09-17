package com.abood.ecommerce.data.datastore

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.abood.ecommerce.data.datastore.PreferencesKeys.APP_ENTRY
import com.abood.ecommerce.data.datastore.PreferencesKeys.APP_ENTRY_Login
import com.abood.ecommerce.data.datastore.PreferencesKeys.AUTH_TOKEN
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.repository.manger.LocalUserManger
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.UUID


class DataStoreManager(private val context: Context) {

    val onboardingCompleted: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[APP_ENTRY] ?: false
        }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[APP_ENTRY] = completed
        }
    }

    val authToken: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[AUTH_TOKEN]
        }

    suspend fun saveAuthToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[AUTH_TOKEN] = token
        }
    }


//    val userData: Flow<UserData?> = context.dataStore.data
//        .map { preferences ->
//            preferences[USER_DATA]?.let { userJson ->
//                Gson().fromJson(userJson, UserData::class.java)
//            }
//        }
//
//
//    suspend fun saveUserData(user: UserData) {
//        val userJson = Gson().toJson(user)
//        context.dataStore.edit { preferences ->
//            preferences[USER_DATA] = userJson
//        }
//    }

    suspend fun clearAuthToken() {
        context.dataStore.edit { preferences ->
            preferences.remove(AUTH_TOKEN)
        }
    }


    // ⬅️ Session Logic
    suspend fun getOrCreateSession(): String {
        val prefs = context.dataStore.data.first()
        val existingSession = prefs[PreferencesKeys.SESSION_KEY]
        return existingSession ?: run {
            val newSession = UUID.randomUUID().toString()
            context.dataStore.edit { preferences ->
                preferences[PreferencesKeys.SESSION_KEY] = newSession
            }
            newSession
        }
    }

    suspend fun readSession(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[PreferencesKeys.SESSION_KEY]
    }



}


class PreferencesManagerImpl(private val context: Context) : LocalUserManger {

    override suspend fun saveAppEntry() {
        context.dataStore.edit { settings ->
            settings[APP_ENTRY] = true
            Log.d("TAG TEST saveEntry","saveAppLogin suspend")
        }
    }

    override fun readAppEntry(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            Log.d("TAG TEST readEntry ${preferences[APP_ENTRY]}","saveAppLogin suspend")
            preferences[APP_ENTRY] ?: false
        }
    }

    override suspend fun saveAppLogin(isLogin: Boolean) {
        context.dataStore.edit { setting ->
            setting[APP_ENTRY_Login] = isLogin
            Log.d("TAG TEST saveLogin","saveAppLogin suspend")
        }
    }

    override fun readAppLogin(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            Log.d("TAG TEST readLogin","readAppLogin suspend ${preferences[APP_ENTRY_Login]}")
            preferences[APP_ENTRY_Login] ?: false
        }
    }

    override suspend fun saveAuthToken(token: String) {
        context.dataStore.edit { settings ->
            settings[AUTH_TOKEN] = token
            Log.d("TAG TEST saveAuthToken", "Auth token saved: $token")
        }
    }

    override fun readAuthToken(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            val token = preferences[AUTH_TOKEN]
            Log.d("TAG TEST readAuthToken", "Auth token read: $token")
            token
        }
    }

    override suspend fun saveAuthUser(user: User) {
        val userJson = Gson().toJson(user)
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.USER_DATA] = userJson
        }
    }

    override fun readAuthUser(): Flow<User?> {
        return context.dataStore.data
            .map { preferences ->
                preferences[PreferencesKeys.USER_DATA]?.let { userJson ->
                    Gson().fromJson(userJson, User::class.java)
                }
            }
    }

}


val  Context.dataStore : DataStore<Preferences> by preferencesDataStore(name = "userSettings")
