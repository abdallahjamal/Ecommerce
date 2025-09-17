package com.abood.ecommerce.data.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKeys {
    val APP_ENTRY = booleanPreferencesKey(name = "appEntry")
    val AUTH_TOKEN = stringPreferencesKey("auth_token")
    val USER_DATA = stringPreferencesKey("user_data")
    val APP_ENTRY_Login = booleanPreferencesKey("app_login")
    val SESSION_KEY = stringPreferencesKey("session_key")
}