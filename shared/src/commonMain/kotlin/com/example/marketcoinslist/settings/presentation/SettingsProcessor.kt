package com.example.marketcoinslist.settings.presentation

import com.example.marketcoinslist.core.notification.NotificationInfo
import com.example.marketcoinslist.core.viewmodel.Processor
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository

class SettingsProcessor(
    private val repository: SettingsRepository
) : Processor<SettingsAction, SettingsSideEffect> {

    override suspend fun process(effect: SettingsSideEffect): SettingsAction {
        return when (effect) {
            is SettingsSideEffect.ChangeCurrency -> safeAction {
                repository.setCurrency(effect.currency)
                SettingsAction.CurrencyUpdated(effect.currency)
            }

            is SettingsSideEffect.ToggleAutoRefresh -> safeAction {
                repository.setAutoRefresh(effect.isEnabled)
                SettingsAction.AutoRefreshUpdated(effect.isEnabled)
            }

            is SettingsSideEffect.ChangeAutoRefreshInterval -> safeAction {
                repository.setAutoRefreshInterval(effect.seconds)
                SettingsAction.AutoRefreshIntervalUpdated(effect.seconds)
            }

            is SettingsSideEffect.ChangeNavBarAlpha -> safeAction {
                repository.setNavBarAlpha(effect.alpha)
                SettingsAction.NavBarAlphaUpdated(effect.alpha)
            }

            is SettingsSideEffect.ClearCache -> safeAction {
                repository.clearCache()
                SettingsAction.CacheCleared(
                    NotificationInfo(
                        message = "Cache cleared successfully",
                        isError = false
                    )
                )
            }
        }
    }

    override fun onError(message: String): SettingsAction {
        return SettingsAction.CacheCleared(
            NotificationInfo(
                message = message,
                isError = true
            )
        )
    }
}