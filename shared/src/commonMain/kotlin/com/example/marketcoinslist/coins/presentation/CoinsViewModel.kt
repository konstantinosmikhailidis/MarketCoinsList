package com.example.marketcoinslist.coins.presentation

import androidx.lifecycle.viewModelScope
import com.example.marketcoinslist.core.viewmodel.BaseViewModel
import com.example.marketcoinslist.core.viewmodel.DispatchersProvider
import com.example.marketcoinslist.core.viewmodel.Mapper
import com.example.marketcoinslist.coins.domain.repository.CoinRepository
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class CoinsStateMapper : Mapper<CoinsState, CoinsState> {
    override fun map(s: CoinsState, vararg args: Any?): CoinsState = s
}

class CoinsViewModel(
    repository: CoinRepository,
    settingsRepository: SettingsRepository,
    dispatchers: DispatchersProvider,
    updater: CoinsUpdater,
    processor: CoinsProcessor
) : BaseViewModel<CoinsState, CoinsAction, CoinsSideEffect, CoinsEvent, CoinsState>(
    initialState = CoinsState(),
    dispatchers = dispatchers,
    initialEffects = setOf(CoinsSideEffect.LoadCoins()),
    updater = updater,
    processor = processor,
    stateUiMapper = CoinsStateMapper()
) {
    init {
        repository.getCoins()
            .onEach { coins ->
                handle(CoinsAction.CoinsUpdated(coins))
            }
            .launchIn(viewModelScope)

        settingsRepository.getCurrency()
            .onEach { currency ->
                handle(CoinsAction.RefreshCoins(isSwipe = false, targetCurrency = currency))
            }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            combine(
                settingsRepository.isAutoRefreshEnabled(),
                settingsRepository.getAutoRefreshInterval()
            ) { isEnabled, intervalSec ->
                if (isEnabled) intervalSec else -1
            }.collectLatest { intervalSec ->
                if (intervalSec > 0) {
                    val actualSeconds = intervalSec.coerceAtLeast(5)
                    while (this.isActive) {
                        delay(actualSeconds.seconds)
                        handle(CoinsAction.RefreshCoins(isSwipe = false))
                    }
                }
            }
        }
    }
}