package com.demo.spacefleet.di

import com.demo.spacefleet.ship.data.DefaultShipRepository
import com.demo.spacefleet.ship.data.KtorRemoteShipDataSource
import com.demo.spacefleet.ship.data.RemoteShipDataSource
import com.demo.spacefleet.ship.domain.ShipRepository
import com.demo.spacefleet.ship.presentation.ship_details.ShipDetailsViewModel
import com.demo.spacefleet.ship.presentation.ship_list.ShipListViewModel
import com.demo.spacefleet.utils.HttpClientFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteShipDataSource).bind<RemoteShipDataSource>()
    singleOf(::DefaultShipRepository).bind<ShipRepository>()

    viewModelOf(::ShipListViewModel)
    viewModelOf(::ShipDetailsViewModel)
}