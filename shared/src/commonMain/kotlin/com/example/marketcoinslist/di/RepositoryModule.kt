package com.example.marketcoinslist.di

import com.example.marketcoinslist.coins.data.repository.CoinRepositoryImpl
import com.example.marketcoinslist.coins.domain.repository.CoinRepository
import com.example.marketcoinslist.coin_details.data.repository.CoinDetailsRepositoryImpl
import com.example.marketcoinslist.coin_details.domain.repository.CoinDetailsRepository
import com.example.marketcoinslist.watch_list.data.repository.WatchListRepositoryImpl
import com.example.marketcoinslist.watch_list.domain.repository.WatchListRepository
import com.example.marketcoinslist.core.datastore.PreferenceDataStore
import com.example.marketcoinslist.core.datastore.PreferenceDataStoreImpl
import com.example.marketcoinslist.settings.data.repository.SettingsRepositoryImpl
import com.example.marketcoinslist.settings.domain.repository.SettingsRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::PreferenceDataStoreImpl) bind PreferenceDataStore::class
    singleOf(::SettingsRepositoryImpl) bind SettingsRepository::class
    singleOf(::CoinRepositoryImpl) bind CoinRepository::class
    singleOf(::CoinDetailsRepositoryImpl) bind CoinDetailsRepository::class
    singleOf(::WatchListRepositoryImpl) bind WatchListRepository::class
}