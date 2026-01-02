package com.demo.spacefleet.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object ShipListRoute: Route

    @Serializable
    data class ShipDetailsRoute(val shipId: String): Route
}