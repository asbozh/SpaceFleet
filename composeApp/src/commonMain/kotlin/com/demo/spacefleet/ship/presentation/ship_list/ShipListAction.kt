package com.demo.spacefleet.ship.presentation.ship_list

sealed interface ShipListAction {
    data class OnShipClicked(val shipId: String): ShipListAction
}