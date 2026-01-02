package com.demo.spacefleet.ship.data

import com.demo.spacefleet.ship.domain.Ship

fun ShipDto.toShip(): Ship {
    return Ship(
        id = this.id,
        name = this.name ?: "Unknown Ship",
        type = type ?: "Unknown Type",
        imageUrl = this.image,
        latitude = this.latitude ?: 0.0,
        longitude = this.longitude ?: 0.0
    )
}