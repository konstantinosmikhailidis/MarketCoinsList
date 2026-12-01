package com.example.marketcoinslist.settings.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getCurrency(): Flow<String>
    suspend fun setCurrency(currency: String)

    fun isAutoRefreshEnabled(): Flow<Boolean>
    suspend fun setAutoRefresh(enabled: Boolean)

    fun getAutoRefreshInterval(): Flow<Int>
    suspend fun setAutoRefreshInterval(seconds: Int)

    fun getNavBarAlpha(): Flow<Float>
    suspend fun setNavBarAlpha(alpha: Float)

    suspend fun clearCache()
}