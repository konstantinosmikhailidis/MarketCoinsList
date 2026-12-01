package com.example.marketcoinslist.settings.presentation

import com.example.marketcoinslist.core.notification.NotificationInfo

data class SettingsState(
    val currency: String = "usd",
    val isAutoRefreshEnabled: Boolean = true,
    val autoRefreshIntervalSec: Int = 30,
    val navBarAlpha: Float = 0.85f,
    val isLoading: Boolean = false
)

sealed interface SettingsAction {
    data class CurrencyUpdated(val currency: String) : SettingsAction
    data class AutoRefreshUpdated(val isEnabled: Boolean) : SettingsAction
    data class AutoRefreshIntervalUpdated(val seconds: Int) : SettingsAction
    data class NavBarAlphaUpdated(val alpha: Float) : SettingsAction
    data class ChangeCurrency(val currency: String) : SettingsAction
    data class ToggleAutoRefresh(val isEnabled: Boolean) : SettingsAction
    data class ChangeAutoRefreshInterval(val seconds: Int) : SettingsAction
    data class ChangeNavBarAlpha(val alpha: Float) : SettingsAction
    data object ClearCache : SettingsAction
    data class CacheCleared(val notificationInfo: NotificationInfo) : SettingsAction
}

sealed interface SettingsSideEffect {
    data class ChangeCurrency(val currency: String) : SettingsSideEffect
    data class ToggleAutoRefresh(val isEnabled: Boolean) : SettingsSideEffect
    data class ChangeAutoRefreshInterval(val seconds: Int) : SettingsSideEffect
    data class ChangeNavBarAlpha(val alpha: Float) : SettingsSideEffect
    data object ClearCache : SettingsSideEffect
}

sealed interface SettingsEvent {
    data class ShowNotification(val notificationInfo: NotificationInfo) : SettingsEvent
}