package com.demo.spacefleet.ship.data

import com.demo.spacefleet.ship.domain.Ship
import com.demo.spacefleet.ship.domain.ShipRepository

class DefaultShipRepository(
    private val remoteShipDataSource: RemoteShipDataSource
): ShipRepository {
    override suspend fun getAllShips(): Result<List<Ship>> {
        return remoteShipDataSource.getAllShips()
            .map { shipsDto ->
                shipsDto.map { it.toShip() }
            }
    }

    override suspend fun getShipById(shipId: String): Result<Ship> {
        return remoteShipDataSource.getShipById(shipId)
            .map { it.toShip() }
    }

}