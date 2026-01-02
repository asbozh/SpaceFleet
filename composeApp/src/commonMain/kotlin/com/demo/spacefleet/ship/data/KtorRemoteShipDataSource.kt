package com.demo.spacefleet.ship.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

private const val BASE_URL = "https://api.spacexdata.com/v4"

class KtorRemoteShipDataSource(
    private val httpClient: HttpClient
): RemoteShipDataSource {

    override suspend fun getAllShips(): Result<List<ShipDto>> {
        return try {
            val shipsDto = httpClient.get("$BASE_URL/ships").body<List<ShipDto>>()
            Result.success(shipsDto)
        } catch (e: Exception) {
            println("Error fetching ships: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun getShipById(shipId: String): Result<ShipDto> {
        return try {
            val shipDto = httpClient.get("$BASE_URL/ships/$shipId").body<ShipDto>()
            Result.success(shipDto)
        } catch (e: Exception) {
            println("Error fetching ship details: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

}