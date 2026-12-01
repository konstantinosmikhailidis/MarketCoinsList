package com.example.marketcoinslist.coins.presentation

import com.example.marketcoinslist.core.notification.LoadingInfo
import com.example.marketcoinslist.core.viewmodel.StateHolder
import com.example.marketcoinslist.core.viewmodel.StateUpdater

class CoinsUpdater : StateUpdater<CoinsState, CoinsAction, CoinsSideEffect, CoinsEvent> {

    override fun update(
        action: CoinsAction,
        currentState: CoinsState
    ): StateHolder<CoinsState, CoinsSideEffect, CoinsEvent> {
        return when (action) {
            is CoinsAction.CoinsUpdated -> {
                StateHolder(currentState.copy(coins = action.coins))
            }
            is CoinsAction.CurrencyChanged -> {
                StateHolder(currentState.copy(currency = action.currency))
            }
            is CoinsAction.RefreshCoins -> {
                StateHolder(
                    state = currentState.copy(currentPage = 1, hasMorePages = true),
                    effects = setOf(CoinsSideEffect.LoadCoins(action.targetCurrency)),
                    events = setOf(
                        if (action.isSwipe) CoinsEvent.ShowLoadingAnimation(null, true)
                        else CoinsEvent.ShowLoadingAnimation(LoadingInfo(), false)
                    )
                )
            }
            is CoinsAction.LoadNextPage -> {
                if (currentState.isLoadingMore || !currentState.hasMorePages) {
                    StateHolder(currentState)
                } else {
                    StateHolder(
                        state = currentState.copy(isLoadingMore = true),
                        effects = setOf(CoinsSideEffect.LoadNextPage(currentState.currentPage + 1))
                    )
                }
            }
            is CoinsAction.PageLoaded -> {
                StateHolder(
                    state = currentState.copy(
                        currentPage = action.nextPage,
                        isLoadingMore = false,
                        hasMorePages = action.hasMorePages
                    )
                )
            }
            is CoinsAction.PageLoadFailed -> {
                StateHolder(
                    state = currentState.copy(isLoadingMore = false),
                    events = setOf(CoinsEvent.ShowNotification(action.notificationInfo))
                )
            }
            is CoinsAction.CoinsRefreshed -> {
                StateHolder(
                    state = currentState.copy(currency = action.currency),
                    events = setOf(
                        CoinsEvent.ShowLoadingAnimation(null)
                    )
                )
            }
            is CoinsAction.RefreshFailed -> {
                StateHolder(
                    state = currentState,
                    events = setOf(
                        CoinsEvent.ShowNotification(action.notificationInfo),
                        CoinsEvent.ShowLoadingAnimation(null)
                    )
                )
            }
            is CoinsAction.ToggleFavorite -> {
                StateHolder(
                    state = currentState,
                    effects = setOf(CoinsSideEffect.ToggleFavorite(action.id))
                )
            }
            is CoinsAction.SetFilter -> {
                StateHolder(currentState.copy(filterType = action.filterType))
            }
        }
    }
}