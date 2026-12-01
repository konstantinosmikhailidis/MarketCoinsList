package com.example.marketcoinslist.coins.presentation

import com.example.marketcoinslist.coins.domain.model.Coin
import com.example.marketcoinslist.core.notification.NotificationInfo
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertNull
import kotlin.test.assertNotNull

class CoinsUpdaterTest {

    private val updater = CoinsUpdater()

    @Test
    fun `RefreshCoins action should reset page to 1 and emit LoadCoins effect`() {
        // Arrange
        val initialState = CoinsState(currentPage = 3, hasMorePages = false)
        val action = CoinsAction.RefreshCoins()

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertEquals(1, result.state.currentPage)
        assertTrue(result.state.hasMorePages)
        assertTrue(
            result.effects.contains(CoinsSideEffect.LoadCoins()),
            "Should emit LoadCoins effect"
        )
    }

    @Test
    fun `LoadNextPage action should set isLoadingMore to true and emit LoadNextPage effect`() {
        // Arrange
        val initialState = CoinsState(currentPage = 1, isLoadingMore = false, hasMorePages = true)
        val action = CoinsAction.LoadNextPage

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertTrue(result.state.isLoadingMore)
        assertTrue(
            result.effects.contains(CoinsSideEffect.LoadNextPage(2)),
            "Should emit LoadNextPage effect for page 2"
        )
    }

    @Test
    fun `PageLoaded action should update currentPage and reset isLoadingMore`() {
        // Arrange
        val initialState = CoinsState(currentPage = 1, isLoadingMore = true)
        val action = CoinsAction.PageLoaded(nextPage = 2, hasMorePages = true)

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertEquals(2, result.state.currentPage)
        assertEquals(false, result.state.isLoadingMore)
        assertEquals(true, result.state.hasMorePages)
    }

    @Test
    fun `CoinsUpdated action should update coins list in state`() {
        // Arrange
        val initialState = CoinsState()
        val mockCoins = listOf(
            Coin(
                id = "bitcoin",
                symbol = "btc",
                name = "Bitcoin",
                imageUrl = "",
                currentPrice = 50000.0,
                priceChangePercentage24h = 5.0,
                marketCapRank = 1,
                isFavorite = false
            )
        )
        val action = CoinsAction.CoinsUpdated(mockCoins)

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertEquals(
            mockCoins,
            result.state.coins,
            "State should contain updated coins"
        )
        assertTrue(
            result.effects.isEmpty(),
            "Should not emit any effects"
        )
        assertTrue(
            result.events.isEmpty(),
            "Should not emit any events"
        )
    }

    @Test
    fun `RefreshFailed action should emit ShowNotification and hide loading animation`() {
        // Arrange
        val initialState = CoinsState()
        val notificationInfo = NotificationInfo("Network error", isError = true)
        val action = CoinsAction.RefreshFailed(notificationInfo)

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertEquals(
            initialState,
            result.state,
            "State should remain unchanged"
        )

        val events = result.events.toList()
        assertEquals(2, events.size, "Should emit 2 events")

        val notificationEvent = events.filterIsInstance<CoinsEvent.ShowNotification>().firstOrNull()
        assertNotNull(notificationEvent, "Should emit ShowNotification event")
        assertEquals("Network error", notificationEvent.notificationInfo.message)

        val loadingEvent = events.filterIsInstance<CoinsEvent.ShowLoadingAnimation>().firstOrNull()
        assertNotNull(loadingEvent, "Should emit ShowLoadingAnimation event")
        assertNull(
            loadingEvent.loadingInfo,
            "LoadingInfo should be null to hide animation"
        )
    }

    @Test
    fun `ToggleFavorite action should emit ToggleFavorite side effect`() {
        // Arrange
        val initialState = CoinsState()
        val action = CoinsAction.ToggleFavorite("ethereum")

        // Act
        val result = updater.update(action, initialState)

        // Assert
        assertEquals(
            initialState,
            result.state,
            "State should remain unchanged"
        )
        assertTrue(
            result.effects.contains(CoinsSideEffect.ToggleFavorite("ethereum")),
            "Should emit ToggleFavorite effect"
        )
        assertTrue(
            result.events.isEmpty(),
            "Should not emit any events"
        )
    }
}