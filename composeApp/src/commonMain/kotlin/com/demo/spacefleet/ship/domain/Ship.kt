package com.demo.spacefleet.ship.domain

data class Ship(
    val id: String,
    val name: String,
    val type: String,
    val imageUrl: String?,
    val latitude: Double?,
    val longitude: Double?
)