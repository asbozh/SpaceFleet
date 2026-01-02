package com.demo.spacefleet.ship.presentation.ship_details

sealed interface ShipDetailsAction {
    data object OnGoBackClicked: ShipDetailsAction
    data object OnShowMapClicked: ShipDetailsAction
}