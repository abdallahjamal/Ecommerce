package com.abood.e_commerce.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.abood.ecommerce.data.datastore.PreferencesKeys
import com.abood.ecommerce.data.datastore.dataStore
import kotlinx.coroutines.flow.first

class SessionManager(private val context: Context) {

    private val dataStore = context.dataStore

    suspend fun saveSessionId(sessionId: String) {
        dataStore.edit { it[PreferencesKeys.SESSION_KEY] = sessionId }
    }

    suspend fun getSessionId(): String? {
        val prefs = dataStore.data.first()
        return prefs[PreferencesKeys.SESSION_KEY]
    }
}
