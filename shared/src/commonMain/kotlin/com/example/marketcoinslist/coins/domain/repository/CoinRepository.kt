package com.example.marketcoinslist.coins.domain.repository

import com.example.marketcoinslist.coins.domain.model.Coin
import kotlinx.coroutines.flow.Flow

interface CoinRepository {
    fun getCoins(): Flow<List<Coin>>
    suspend fun refreshCoins(page: Int = 1, perPage: Int = 50, currency: String? = null): Result<Boolean>
    fun getFavoriteCoins(): Flow<List<Coin>>
    suspend fun toggleFavorite(coinId: String)
}