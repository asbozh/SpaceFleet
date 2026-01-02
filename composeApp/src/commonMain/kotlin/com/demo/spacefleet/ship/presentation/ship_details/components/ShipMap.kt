package com.demo.spacefleet.ship.presentation.ship_details.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun ShipMap(
    latitude: Double,
    longitude: Double,
    shipName: String,
    modifier: Modifier = Modifier
)