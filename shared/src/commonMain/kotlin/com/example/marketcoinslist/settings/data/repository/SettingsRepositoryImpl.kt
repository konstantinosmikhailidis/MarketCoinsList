package com.example.marketcoinslist.settings.data.repository

import com.example.marketcoinslist.core.datastore.PreferenceDataStore
import com.example.marketcoinslist.database.MarketCoinsDatabase
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class SettingsRepositoryImpl(
    private val preferenceDataStore: PreferenceDataStore,
    private val database: MarketCoinsDatabase
) : SettingsRepository {

    override fun getCurrency(): Flow<String> {
        return preferenceDataStore.getString(KEY_CURRENCY, DEFAULT_CURRENCY)
    }

    override suspend fun setCurrency(currency: String) {
        preferenceDataStore.saveString(KEY_CURRENCY, currency)
    }

    override fun isAutoRefreshEnabled(): Flow<Boolean> {
        return preferenceDataStore.getBoolean(KEY_AUTO_REFRESH, true)
    }

    override suspend fun setAutoRefresh(enabled: Boolean) {
        preferenceDataStore.saveBoolean(KEY_AUTO_REFRESH, enabled)
    }

    override fun getAutoRefreshInterval(): Flow<Int> {
        return preferenceDataStore.getInt(KEY_AUTO_REFRESH_INTERVAL, DEFAULT_AUTO_REFRESH_INTERVAL)
    }

    override suspend fun setAutoRefreshInterval(seconds: Int) {
        preferenceDataStore.saveInt(KEY_AUTO_REFRESH_INTERVAL, seconds)
    }

    override fun getNavBarAlpha(): Flow<Float> {
        return preferenceDataStore.getFloat(KEY_NAV_BAR_ALPHA, DEFAULT_NAV_BAR_ALPHA)
    }

    override suspend fun setNavBarAlpha(alpha: Float) {
        preferenceDataStore.saveFloat(KEY_NAV_BAR_ALPHA, alpha)
    }

    override suspend fun clearCache() {
        withContext(Dispatchers.IO) {
            preferenceDataStore.clearAll()
            database.marketCoinsDatabaseQueries.deleteAllCoins()
        }
    }

    companion object {
        private const val KEY_CURRENCY = "key_currency"
        private const val KEY_AUTO_REFRESH = "key_auto_refresh"
        private const val KEY_AUTO_REFRESH_INTERVAL = "key_auto_refresh_interval"
        private const val KEY_NAV_BAR_ALPHA = "key_nav_bar_alpha"
        private const val DEFAULT_CURRENCY = "usd"
        private const val DEFAULT_AUTO_REFRESH_INTERVAL = 30
        private const val DEFAULT_NAV_BAR_ALPHA = 0.85f
    }
}