package com.example.marketcoinslist.coins.presentation

import com.example.marketcoinslist.coins.domain.model.Coin
import com.example.marketcoinslist.core.notification.LoadingInfo
import com.example.marketcoinslist.core.notification.NotificationInfo

data class CoinsState(
    val coins: List<Coin> = emptyList(),
    val filterType: FilterType = FilterType.ALL,
    val currency: String = "usd",
    val currentPage: Int = 1,
    val isLoadingMore: Boolean = false,
    val hasMorePages: Boolean = true
)

enum class FilterType {
    ALL, TOP_50, GAINERS, LOSERS
}

sealed interface CoinsAction {
    data class CoinsUpdated(val coins: List<Coin>) : CoinsAction
    data class CurrencyChanged(val currency: String) : CoinsAction
    data class RefreshCoins(val isSwipe: Boolean = false, val targetCurrency: String? = null) : CoinsAction
    data class CoinsRefreshed(val currency: String) : CoinsAction
    data class RefreshFailed(val notificationInfo: NotificationInfo) : CoinsAction
    data class ToggleFavorite(val id: String) : CoinsAction
    data class SetFilter(val filterType: FilterType) : CoinsAction
    data object LoadNextPage : CoinsAction
    data class PageLoaded(val nextPage: Int, val hasMorePages: Boolean) : CoinsAction
    data class PageLoadFailed(val notificationInfo: NotificationInfo) : CoinsAction
}

sealed interface CoinsSideEffect {
    data class LoadCoins(val targetCurrency: String? = null) : CoinsSideEffect
    data class LoadNextPage(val page: Int) : CoinsSideEffect
    data class ToggleFavorite(val id: String) : CoinsSideEffect
}

sealed interface CoinsEvent {
    data class ShowNotification(val notificationInfo: NotificationInfo) : CoinsEvent
    data class ShowLoadingAnimation(val loadingInfo: LoadingInfo?, val isSwipeRefresh: Boolean = false): CoinsEvent
}