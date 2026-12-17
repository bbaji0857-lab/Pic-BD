package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pic_bd_prefs")

data class UserSettings(
    val displayName: String = "Pic BD Explorer",
    val hdDownloads: Boolean = true,
    val recentSearches: List<String> = emptyList()
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val HD_DOWNLOADS = booleanPreferencesKey("hd_downloads")
        val RECENT_SEARCHES = stringPreferencesKey("recent_searches")
    }

    val userSettings: Flow<UserSettings> = context.dataStore.data.map { prefs ->
        val searchesRaw = prefs[Keys.RECENT_SEARCHES].orEmpty()
        val searches = if (searchesRaw.isBlank()) {
            emptyList()
        } else {
            searchesRaw.split("|").filter { it.isNotBlank() }
        }
        UserSettings(
            displayName = prefs[Keys.DISPLAY_NAME]?.takeIf { it.isNotBlank() } ?: "Pic BD Explorer",
            hdDownloads = prefs[Keys.HD_DOWNLOADS] ?: true,
            recentSearches = searches
        )
    }

    suspend fun updateDisplayName(name: String) {
        val trimmed = name.trim().take(32)
        if (trimmed.isNotEmpty()) {
            context.dataStore.edit { prefs ->
                prefs[Keys.DISPLAY_NAME] = trimmed
            }
        }
    }

    suspend fun setHdDownloads(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.HD_DOWNLOADS] = enabled
        }
    }

    suspend fun addSearchQuery(query: String) {
        val clean = query.trim().replace("|", " ")
        if (clean.isBlank()) return
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.RECENT_SEARCHES].orEmpty()
                .split("|")
                .filter { it.isNotBlank() && !it.equals(clean, ignoreCase = true) }
            val updated = (listOf(clean) + current).take(8)
            prefs[Keys.RECENT_SEARCHES] = updated.joinToString("|")
        }
    }

    suspend fun clearSearchHistory() {
        context.dataStore.edit { prefs ->
            prefs.remove(Keys.RECENT_SEARCHES)
        }
    }
}
