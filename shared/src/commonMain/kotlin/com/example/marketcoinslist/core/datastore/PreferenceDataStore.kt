package com.example.marketcoinslist.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Modern, fully asynchronous Key-Value Cache powered by Jetpack DataStore Preferences & Kotlin Flow.
 *
 * Replaces deprecated SharedPreferences / EncryptedSharedPreferences with reactive, thread-safe,
 * non-blocking Flow streams for read and write operations.
 */
interface PreferenceDataStore {
    fun getString(key: String, defaultValue: String): Flow<String>
    suspend fun saveString(key: String, value: String)

    fun getBoolean(key: String, defaultValue: Boolean): Flow<Boolean>
    suspend fun saveBoolean(key: String, value: Boolean)

    fun getFloat(key: String, defaultValue: Float): Flow<Float>
    suspend fun saveFloat(key: String, value: Float)

    fun getInt(key: String, defaultValue: Int): Flow<Int>
    suspend fun saveInt(key: String, value: Int)

    suspend fun clearAll()
}

class PreferenceDataStoreImpl(
    private val dataStore: DataStore<Preferences>
) : PreferenceDataStore {

    override fun getString(key: String, defaultValue: String): Flow<String> {
        val prefKey = stringPreferencesKey(key)
        return dataStore.data.map { preferences ->
            preferences[prefKey] ?: defaultValue
        }
    }

    override suspend fun saveString(key: String, value: String) {
        val prefKey = stringPreferencesKey(key)
        dataStore.edit { preferences ->
            preferences[prefKey] = value
        }
    }

    override fun getBoolean(key: String, defaultValue: Boolean): Flow<Boolean> {
        val prefKey = booleanPreferencesKey(key)
        return dataStore.data.map { preferences ->
            preferences[prefKey] ?: defaultValue
        }
    }

    override suspend fun saveBoolean(key: String, value: Boolean) {
        val prefKey = booleanPreferencesKey(key)
        dataStore.edit { preferences ->
            preferences[prefKey] = value
        }
    }

    override fun getFloat(key: String, defaultValue: Float): Flow<Float> {
        val prefKey = floatPreferencesKey(key)
        return dataStore.data.map { preferences ->
            preferences[prefKey] ?: defaultValue
        }
    }

    override suspend fun saveFloat(key: String, value: Float) {
        val prefKey = floatPreferencesKey(key)
        dataStore.edit { preferences ->
            preferences[prefKey] = value
        }
    }

    override fun getInt(key: String, defaultValue: Int): Flow<Int> {
        val prefKey = intPreferencesKey(key)
        return dataStore.data.map { preferences ->
            preferences[prefKey] ?: defaultValue
        }
    }

    override suspend fun saveInt(key: String, value: Int) {
        val prefKey = intPreferencesKey(key)
        dataStore.edit { preferences ->
            preferences[prefKey] = value
        }
    }

    override suspend fun clearAll() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}