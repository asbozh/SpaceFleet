package com.demo.spacefleet.ship.presentation.ship_details

import com.demo.spacefleet.ship.domain.Ship

data class ShipDetailsState(
    val ship: Ship? = null,
    val isLoading: Boolean = false,
    val isMapVisible: Boolean = false
)