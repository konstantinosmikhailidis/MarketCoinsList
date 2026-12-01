package com.example.marketcoinslist.coins.presentation

import com.example.marketcoinslist.core.viewmodel.Processor
import com.example.marketcoinslist.coins.domain.repository.CoinRepository
import com.example.marketcoinslist.core.notification.NotificationInfo
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import marketcoinslist.shared.generated.resources.Res
import marketcoinslist.shared.generated.resources.failed_to_load_coins
import org.jetbrains.compose.resources.getString

class CoinsProcessor(
    private val repository: CoinRepository,
    private val settingsRepository: SettingsRepository
) : Processor<CoinsAction, CoinsSideEffect> {

    override suspend fun process(effect: CoinsSideEffect): CoinsAction {
        return when (effect) {
            is CoinsSideEffect.LoadCoins -> loadCoins(effect.targetCurrency)
            is CoinsSideEffect.LoadNextPage -> loadNextPage(effect)
            is CoinsSideEffect.ToggleFavorite -> toggleFavorite(effect)
        }
    }

    private suspend fun loadCoins(targetCurrency: String?) = safeAction(
        defaultErrorMessage = getString(Res.string.failed_to_load_coins)
    ) {
        val currency = targetCurrency ?: settingsRepository.getCurrency().first()
        val result = repository.refreshCoins(page = 1, currency = currency)
        if (result.isSuccess) {
            CoinsAction.CoinsRefreshed(currency)
        } else {
            val message = result.exceptionOrNull()?.message
                ?: getString(Res.string.failed_to_load_coins)
            CoinsAction.RefreshFailed(NotificationInfo(message = message))
        }
    }

    private suspend fun loadNextPage(effect: CoinsSideEffect.LoadNextPage) = safeAction(
        defaultMessage = getString(Res.string.failed_to_load_coins)
    ) {
        val result = repository.refreshCoins(page = effect.page)
        if (result.isSuccess) {
            CoinsAction.PageLoaded(effect.page, result.getOrDefault(false))
        } else {
            val message = result.exceptionOrNull()?.message
                ?: getString(Res.string.failed_to_load_coins)
            CoinsAction.PageLoadFailed(NotificationInfo(message = message))
        }
    }

    private suspend fun toggleFavorite(effect: CoinsSideEffect.ToggleFavorite) = safeAction {
        repository.toggleFavorite(effect.id)
        val currency = settingsRepository.getCurrency().first()
        CoinsAction.CoinsRefreshed(currency)
    }

    override fun onError(message: String): CoinsAction {
        return CoinsAction.RefreshFailed(
            NotificationInfo(
                message = message
            )
        )
    }
}