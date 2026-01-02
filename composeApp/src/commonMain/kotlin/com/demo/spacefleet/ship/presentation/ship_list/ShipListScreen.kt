@file:OptIn(ExperimentalMaterial3Api::class)

package com.demo.spacefleet.ship.presentation.ship_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.demo.spacefleet.ship.domain.Ship
import com.demo.spacefleet.ship.presentation.ship_list.components.ShipList
import com.demo.spacefleet.theme.SpaceFleetTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import spacefleet.composeapp.generated.resources.Res
import spacefleet.composeapp.generated.resources.app_name

@Composable
fun ShipListRoot(
    viewModel: ShipListViewModel,
    onShipClick: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ShipListScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is ShipListAction.OnShipClicked -> onShipClick(action.shipId)
                else -> viewModel.onAction(action)
            }
        }
    )
}


@Composable
fun ShipListScreen(
    state: ShipListState,
    onAction: (ShipListAction) -> Unit,
) {
    val shipsResultListState = rememberLazyListState()
    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(Res.string.app_name)
                    )
                }
            )
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            ShipList(
                ships = state.ships,
                onShipClick = { ship ->
                    onAction(ShipListAction.OnShipClicked(ship.id))
                },
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = innerPadding,
                scrollState = shipsResultListState
            )
        }
    }
}


@Preview
@Composable
private fun Preview() {
    SpaceFleetTheme(useDarkTheme = false) {
        ShipListScreen(
            state = ShipListState(
                ships = testShips,
                isLoading = false
            ),
            onAction = {}
        )
    }
}

@Preview
@Composable
private fun PreviewLoading() {
    SpaceFleetTheme(useDarkTheme = false) {
        ShipListScreen(
            state = ShipListState(
                isLoading = true
            ),
            onAction = {}
        )
    }
}

val testShips = listOf(
    Ship(
        id = "preview_1",
        name = "American Champion",
        type = "Tug",
        imageUrl = null,
        latitude = 0.0,
        longitude = 0.0
    ),
    Ship(
        id = "preview_2",
        name = "American Mid",
        type = "Tug",
        imageUrl = null,
        latitude = 0.0,
        longitude = 0.0
    ),
    Ship(
        id = "preview_3",
        name = "Just Read The Instructions",
        type = "Autonomous Spaceport Drone Ship",
        imageUrl = null,
        latitude = 28.4158,
        longitude = -80.6038
    ),
    Ship(
        id = "preview_4",
        name = "Of Course I Still Love You",
        type = "Autonomous Spaceport Drone Ship",
        imageUrl = "https://i.imgur.com/28dCx6G.jpg",
        latitude = 33.7292,
        longitude = -118.2620
    ),
    Ship(
        id = "preview_5",
        name = "Mr. Steven",
        type = "High Speed Craft",
        imageUrl = null,
        latitude = 0.0,
        longitude = 0.0
    ),
    Ship(
        id = "preview_6",
        name = "GO Ms. Tree",
        type = "Fairing Recovery",
        imageUrl = null,
        latitude = 28.4,
        longitude = -80.6
    ),
    Ship(
        id = "preview_7",
        name = "Falcon 9 Support",
        type = "Tug",
        imageUrl = null,
        latitude = 0.0,
        longitude = 0.0
    )
)