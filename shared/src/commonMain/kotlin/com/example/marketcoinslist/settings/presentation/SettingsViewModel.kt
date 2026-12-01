package com.example.marketcoinslist.settings.presentation

import androidx.lifecycle.viewModelScope
import com.example.marketcoinslist.core.viewmodel.BaseViewModel
import com.example.marketcoinslist.core.viewmodel.DispatchersProvider
import com.example.marketcoinslist.core.viewmodel.Mapper
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class SettingsStateMapper : Mapper<SettingsState, SettingsState> {
    override fun map(s: SettingsState, vararg args: Any?): SettingsState = s
}

class SettingsViewModel(
    repository: SettingsRepository,
    dispatchers: DispatchersProvider,
    updater: SettingsUpdater,
    processor: SettingsProcessor
) : BaseViewModel<SettingsState, SettingsAction, SettingsSideEffect, SettingsEvent, SettingsState>(
    initialState = SettingsState(),
    dispatchers = dispatchers,
    updater = updater,
    processor = processor,
    stateUiMapper = SettingsStateMapper()
) {

    init {
        repository.getCurrency()
            .onEach { currency ->
                handle(SettingsAction.CurrencyUpdated(currency))
            }
            .launchIn(viewModelScope)

        repository.isAutoRefreshEnabled()
            .onEach { isEnabled ->
                handle(SettingsAction.AutoRefreshUpdated(isEnabled))
            }
            .launchIn(viewModelScope)

        repository.getAutoRefreshInterval()
            .onEach { seconds ->
                handle(SettingsAction.AutoRefreshIntervalUpdated(seconds))
            }
            .launchIn(viewModelScope)

        repository.getNavBarAlpha()
            .onEach { alpha ->
                handle(SettingsAction.NavBarAlphaUpdated(alpha))
            }
            .launchIn(viewModelScope)
    }
}