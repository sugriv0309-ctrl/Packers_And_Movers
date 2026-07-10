package com.packersmovers.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "session")

/**
 * Persists the JWT + logged-in user's role/id/name across app restarts.
 * Role drives which nav graph (customer vs mover) the app opens into.
 */
@Singleton
class SessionManager @Inject constructor(private val context: Context) {

    private object Keys {
        val TOKEN = stringPreferencesKey("token")
        val ROLE = stringPreferencesKey("role")
        val USER_ID = stringPreferencesKey("user_id")
        val NAME = stringPreferencesKey("name")
        val EMAIL = stringPreferencesKey("email")
    }

    val tokenFlow: Flow<String?> = context.dataStore.data.map { it[Keys.TOKEN] }
    val roleFlow: Flow<String?> = context.dataStore.data.map { it[Keys.ROLE] }

    suspend fun getToken(): String? = context.dataStore.data.first()[Keys.TOKEN]
    suspend fun getRole(): String? = context.dataStore.data.first()[Keys.ROLE]
    suspend fun getUserId(): String? = context.dataStore.data.first()[Keys.USER_ID]
    suspend fun getName(): String? = context.dataStore.data.first()[Keys.NAME]

    suspend fun saveSession(token: String, role: String, userId: String, name: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.TOKEN] = token
            prefs[Keys.ROLE] = role
            prefs[Keys.USER_ID] = userId
            prefs[Keys.NAME] = name
            prefs[Keys.EMAIL] = email
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }

    suspend fun isLoggedIn(): Boolean = getToken() != null
}
