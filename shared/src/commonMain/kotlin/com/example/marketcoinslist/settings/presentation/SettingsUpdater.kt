package com.example.marketcoinslist.settings.presentation

import com.example.marketcoinslist.core.viewmodel.StateHolder
import com.example.marketcoinslist.core.viewmodel.StateUpdater

class SettingsUpdater : StateUpdater<SettingsState, SettingsAction, SettingsSideEffect, SettingsEvent> {

    override fun update(
        action: SettingsAction,
        currentState: SettingsState
    ): StateHolder<SettingsState, SettingsSideEffect, SettingsEvent> {
        return when (action) {
            is SettingsAction.CurrencyUpdated -> {
                StateHolder(currentState.copy(currency = action.currency))
            }
            is SettingsAction.AutoRefreshUpdated -> {
                StateHolder(currentState.copy(isAutoRefreshEnabled = action.isEnabled))
            }
            is SettingsAction.AutoRefreshIntervalUpdated -> {
                StateHolder(currentState.copy(autoRefreshIntervalSec = action.seconds))
            }
            is SettingsAction.ChangeAutoRefreshInterval -> {
                StateHolder(
                    state = currentState.copy(autoRefreshIntervalSec = action.seconds),
                    effects = setOf(SettingsSideEffect.ChangeAutoRefreshInterval(action.seconds))
                )
            }
            is SettingsAction.NavBarAlphaUpdated -> {
                StateHolder(currentState.copy(navBarAlpha = action.alpha))
            }
            is SettingsAction.ChangeCurrency -> {
                StateHolder(
                    state = currentState,
                    effects = setOf(SettingsSideEffect.ChangeCurrency(action.currency))
                )
            }
            is SettingsAction.ToggleAutoRefresh -> {
                StateHolder(
                    state = currentState,
                    effects = setOf(SettingsSideEffect.ToggleAutoRefresh(action.isEnabled))
                )
            }
            is SettingsAction.ChangeNavBarAlpha -> {
                StateHolder(
                    state = currentState.copy(navBarAlpha = action.alpha),
                    effects = setOf(SettingsSideEffect.ChangeNavBarAlpha(action.alpha))
                )
            }
            is SettingsAction.ClearCache -> {
                StateHolder(
                    state = currentState.copy(isLoading = true),
                    effects = setOf(SettingsSideEffect.ClearCache)
                )
            }
            is SettingsAction.CacheCleared -> {
                StateHolder(
                    state = currentState.copy(isLoading = false),
                    events = setOf(SettingsEvent.ShowNotification(action.notificationInfo))
                )
            }
        }
    }
}