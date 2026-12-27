package com.sparko.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "session")
private val SESSION_KEY = stringPreferencesKey("session")
private val sessionJson = Json { ignoreUnknownKeys = true }

class SessionStore(private val context: Context) {
    val session: Flow<StoredSession?> = context.sessionDataStore.data.map { preferences ->
        preferences[SESSION_KEY]?.let { sessionJson.decodeFromString<StoredSession>(it) }
    }

    suspend fun save(session: StoredSession) {
        context.sessionDataStore.edit { preferences ->
            preferences[SESSION_KEY] = sessionJson.encodeToString(StoredSession.serializer(), session)
        }
    }

    suspend fun clear() {
        context.sessionDataStore.edit { preferences -> preferences.remove(SESSION_KEY) }
    }
}