package com.example.marketcoinslist.di

import com.example.marketcoinslist.core.viewmodel.DispatchersProvider
import com.example.marketcoinslist.core.viewmodel.DispatchersProviderBase
import com.example.marketcoinslist.coins.presentation.CoinsProcessor
import com.example.marketcoinslist.coins.presentation.CoinsUpdater
import com.example.marketcoinslist.coins.presentation.CoinsViewModel
import com.example.marketcoinslist.coin_details.presentation.CoinDetailsProcessor
import com.example.marketcoinslist.coin_details.presentation.CoinDetailsUpdater
import com.example.marketcoinslist.coin_details.presentation.CoinDetailsViewModel
import com.example.marketcoinslist.watch_list.presentation.WatchListProcessor
import com.example.marketcoinslist.watch_list.presentation.WatchListUpdater
import com.example.marketcoinslist.watch_list.presentation.WatchListViewModel
import com.example.marketcoinslist.settings.presentation.SettingsProcessor
import com.example.marketcoinslist.settings.presentation.SettingsUpdater
import com.example.marketcoinslist.settings.presentation.SettingsViewModel
import org.koin.dsl.module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind

val presentationModule = module {
    singleOf(::DispatchersProviderBase) bind DispatchersProvider::class
    
    // Coin List
    factoryOf(::CoinsUpdater)
    factoryOf(::CoinsProcessor)
    factoryOf(::CoinsViewModel)

    // Coin Details
    factoryOf(::CoinDetailsUpdater)
    factoryOf(::CoinDetailsProcessor)
    factoryOf(::CoinDetailsViewModel)

    // Watch List
    factoryOf(::WatchListUpdater)
    factoryOf(::WatchListProcessor)
    factoryOf(::WatchListViewModel)

    // Settings
    factoryOf(::SettingsUpdater)
    factoryOf(::SettingsProcessor)
    factoryOf(::SettingsViewModel)
}
