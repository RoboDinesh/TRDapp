package com.spindare.truthordare.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.spindare.truthordare.data.model.Player
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "spin_dare_prefs")

class AppPreferences(context: Context) {
    private val store = context.dataStore
    private val gson = Gson()

    private object Keys {
        val players = stringPreferencesKey("players_json")
        val gamesPlayed = intPreferencesKey("games_played")
        val currentStreak = intPreferencesKey("current_streak")
        val lastPlayed = longPreferencesKey("last_played")
        val darkMode = intPreferencesKey("dark_mode") // 1=dark,0=light,-1=system
    }

    val playersFlow: Flow<List<Player>> = store.data.map { prefs ->
        prefs[Keys.players]?.let {
            gson.fromJson(it, Array<Player>::class.java).toList()
        } ?: emptyList()
    }

    val gamesPlayedFlow: Flow<Int> = store.data.map { it[Keys.gamesPlayed] ?: 0 }
    val currentStreakFlow: Flow<Int> = store.data.map { it[Keys.currentStreak] ?: 0 }
    val darkModeFlow: Flow<Int> = store.data.map { it[Keys.darkMode] ?: -1 }

    suspend fun savePlayers(players: List<Player>) {
        store.edit { prefs ->
            prefs[Keys.players] = gson.toJson(players)
        }
    }

    suspend fun incrementGameAndStreak() {
        store.edit { prefs ->
            val nowDay = System.currentTimeMillis() / (1000 * 60 * 60 * 24)
            val last = prefs[Keys.lastPlayed] ?: -1L
            val streak = prefs[Keys.currentStreak] ?: 0
            val newStreak = when {
                last == nowDay -> streak
                last == nowDay - 1 -> streak + 1
                else -> 1
            }
            prefs[Keys.gamesPlayed] = (prefs[Keys.gamesPlayed] ?: 0) + 1
            prefs[Keys.currentStreak] = newStreak
            prefs[Keys.lastPlayed] = nowDay
        }
    }

    suspend fun setDarkMode(mode: Int) {
        store.edit { it[Keys.darkMode] = mode }
    }
}
package com.spindare.truthordare.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "app_preferences")

/**
 * Manages app preferences using DataStore
 */
class AppPreferences(context: Context) {
    private val dataStore = context.dataStore
    
    companion object {
        private val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        private val SOUND_EFFECTS_KEY = booleanPreferencesKey("sound_effects")
        private val GAMES_PLAYED_KEY = intPreferencesKey("games_played")
        private val LAST_PLAYED_DATE_KEY = longPreferencesKey("last_played_date")
        private val CURRENT_STREAK_KEY = intPreferencesKey("current_streak")
        private val HAS_SEEN_ONBOARDING_KEY = booleanPreferencesKey("has_seen_onboarding")
        private val HAS_RATED_KEY = booleanPreferencesKey("has_rated")
    }
    
    val darkMode: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[DARK_MODE_KEY] ?: false
    }
    
    val soundEffects: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[SOUND_EFFECTS_KEY] ?: true
    }
    
    val gamesPlayed: Flow<Int> = dataStore.data.map { preferences ->
        preferences[GAMES_PLAYED_KEY] ?: 0
    }
    
    val currentStreak: Flow<Int> = dataStore.data.map { preferences ->
        preferences[CURRENT_STREAK_KEY] ?: 0
    }
    
    val hasSeenOnboarding: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[HAS_SEEN_ONBOARDING_KEY] ?: false
    }
    
    val hasRated: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[HAS_RATED_KEY] ?: false
    }
    
    suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
        }
    }
    
    suspend fun setSoundEffects(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[SOUND_EFFECTS_KEY] = enabled
        }
    }
    
    suspend fun incrementGamesPlayed() {
        dataStore.edit { preferences ->
            val current = preferences[GAMES_PLAYED_KEY] ?: 0
            preferences[GAMES_PLAYED_KEY] = current + 1
            
            // Update streak
            val lastPlayed = preferences[LAST_PLAYED_DATE_KEY] ?: 0L
            val today = System.currentTimeMillis()
            val daysSinceLastPlay = (today - lastPlayed) / (1000 * 60 * 60 * 24)
            
            val currentStreak = preferences[CURRENT_STREAK_KEY] ?: 0
            if (daysSinceLastPlay == 0L) {
                // Same day, don't increment
            } else if (daysSinceLastPlay == 1L) {
                // Consecutive day
                preferences[CURRENT_STREAK_KEY] = currentStreak + 1
            } else {
                // Streak broken
                preferences[CURRENT_STREAK_KEY] = 1
            }
            
            preferences[LAST_PLAYED_DATE_KEY] = today
        }
    }
    
    suspend fun setHasSeenOnboarding(hasSeen: Boolean) {
        dataStore.edit { preferences ->
            preferences[HAS_SEEN_ONBOARDING_KEY] = hasSeen
        }
    }
    
    suspend fun setHasRated(hasRated: Boolean) {
        dataStore.edit { preferences ->
            preferences[HAS_RATED_KEY] = hasRated
        }
    }
}

