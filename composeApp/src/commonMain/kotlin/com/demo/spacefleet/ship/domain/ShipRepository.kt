package com.demo.spacefleet.ship.domain

interface ShipRepository {
    suspend fun getAllShips(): Result<List<Ship>>
    suspend fun getShipById(shipId: String): Result<Ship>
}