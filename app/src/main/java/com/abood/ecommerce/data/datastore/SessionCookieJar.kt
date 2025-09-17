package com.abood.e_commerce.data.datastore

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl

class SessionCookieJar(
    private val sessionManager: SessionManager
) : CookieJar {

    override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
        cookies.find { it.name == "sessionid" }?.let { cookie ->
            CoroutineScope(Dispatchers.IO).launch {
                sessionManager.saveSessionId(cookie.value)
            }
        }
    }

    override fun loadForRequest(url: HttpUrl): List<Cookie> {
        val storedCookie = runBlocking { sessionManager.getSessionId() }
        return if (!storedCookie.isNullOrEmpty()) {
            listOf(
                Cookie.Builder()
                    .domain(url.host)
                    .path("/")
                    .name("sessionid")
                    .value(storedCookie)
                    .httpOnly()
                    .build()
            )
        } else emptyList()
    }
}
