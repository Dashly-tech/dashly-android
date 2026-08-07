package com.alizadeturkan.dashly.core.network

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit


@Singleton
class PersistentCookieJar @Inject constructor(
    @ApplicationContext context: Context
) : CookieJar {

    private val prefs = context.getSharedPreferences("dashly_auth_cookies", Context.MODE_PRIVATE)
    private val cookieCache = mutableListOf<Cookie>()
    private var cachedHost: String? = null

    init {
        loadFromPrefs()
    }

    override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
        if (cookies.isEmpty()) return
        cachedHost = url.host
        cookieCache.removeAll { old -> cookies.any { it.name == old.name } }
        cookieCache.addAll(cookies)
        persistToPrefs(url.host)
    }

    override fun loadForRequest(url: HttpUrl): List<Cookie> {
        val now = System.currentTimeMillis()
        val valid = cookieCache.filter { it.expiresAt > now }
        if (valid.size != cookieCache.size) {
            cookieCache.clear()
            cookieCache.addAll(valid)
            persistToPrefs(cachedHost ?: url.host)
        }
        return valid
    }

    fun clear() {
        cookieCache.clear()
        cachedHost = null
        prefs.edit { clear() }
    }

    private fun persistToPrefs(host: String) {
        val serialized = cookieCache.joinToString("\n") { it.toString() }
        prefs.edit {
            putString(KEY_COOKIES, serialized)
                .putString(KEY_HOST, host)
        }
    }

    private fun loadFromPrefs() {
        val host = prefs.getString(KEY_HOST, null) ?: return
        val raw = prefs.getString(KEY_COOKIES, null) ?: return
        cachedHost = host
        val url = HttpUrl.Builder().scheme("https").host(host).build()
        raw.lineSequence()
            .filter { it.isNotBlank() }
            .forEach { line ->
                Cookie.parse(url, line)?.let { cookieCache.add(it) }
            }
    }

    companion object {
        private const val KEY_COOKIES = "cookies"
        private const val KEY_HOST = "host"
    }
}