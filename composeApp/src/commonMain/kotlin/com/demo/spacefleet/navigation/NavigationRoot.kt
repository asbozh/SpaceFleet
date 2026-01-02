package com.demo.spacefleet.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.demo.spacefleet.ship.presentation.ship_details.ShipDetailsRoot
import com.demo.spacefleet.ship.presentation.ship_details.ShipDetailsViewModel
import com.demo.spacefleet.ship.presentation.ship_list.ShipListRoot
import com.demo.spacefleet.ship.presentation.ship_list.ShipListViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavigationRoot() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Route.ShipListRoute
    ) {
        composable<Route.ShipListRoute> {
            val viewModel = koinViewModel<ShipListViewModel>()
            ShipListRoot(
                viewModel = viewModel,
                onShipClick = { shipId ->
                    navController.navigate(Route.ShipDetailsRoute(shipId))
                }
            )
        }
        composable<Route.ShipDetailsRoute> {
            val shipId = it.toRoute<Route.ShipDetailsRoute>().shipId
            val viewModel = koinViewModel<ShipDetailsViewModel>()
            ShipDetailsRoot(
                shipId = shipId,
                viewModel = viewModel,
                onGoBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}