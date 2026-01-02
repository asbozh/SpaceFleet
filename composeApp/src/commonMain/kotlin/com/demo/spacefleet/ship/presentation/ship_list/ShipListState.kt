package com.demo.spacefleet.ship.presentation.ship_list

import com.demo.spacefleet.ship.domain.Ship

data class ShipListState(
    val ships: List<Ship> = emptyList(),
    val isLoading: Boolean = false
)