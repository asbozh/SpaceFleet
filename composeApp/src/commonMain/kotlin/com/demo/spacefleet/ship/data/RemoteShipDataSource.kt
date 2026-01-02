package com.demo.spacefleet.ship.data

interface RemoteShipDataSource {
    suspend fun getAllShips(): Result<List<ShipDto>>
    suspend fun getShipById(shipId: String): Result<ShipDto>
}