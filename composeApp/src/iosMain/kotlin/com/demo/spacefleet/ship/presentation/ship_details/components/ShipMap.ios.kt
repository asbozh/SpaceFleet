@file:OptIn(ExperimentalForeignApi::class)

package com.demo.spacefleet.ship.presentation.ship_details.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreLocation.CLLocationCoordinate2DMake
import platform.MapKit.MKCoordinateRegionMakeWithDistance
import platform.MapKit.MKMapView
import platform.MapKit.MKPointAnnotation

@Composable
actual fun ShipMap(
    latitude: Double,
    longitude: Double,
    shipName: String,
    modifier: Modifier
) {
    val coordinate = remember(latitude, longitude) {
        CLLocationCoordinate2DMake(latitude, longitude)
    }

    val annotation = remember(coordinate, shipName) {
        MKPointAnnotation().apply {
            setCoordinate(coordinate)
            setTitle(title)
        }
    }

    UIKitView(
        factory = {
            MKMapView().apply {
                // Initialize the map
                setShowsUserLocation(true)
            }
        },
        update = { mapView ->
            // Update the map when data changes
            mapView.addAnnotation(annotation)

            // Zoom to location (10km region)
            val region = MKCoordinateRegionMakeWithDistance(
                centerCoordinate = coordinate,
                latitudinalMeters = 10000.0,
                longitudinalMeters = 10000.0
            )
            mapView.setRegion(region, animated = true)
        },
        modifier = modifier
    )
}