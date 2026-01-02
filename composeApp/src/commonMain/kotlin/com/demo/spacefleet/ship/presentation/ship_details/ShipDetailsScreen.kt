package com.demo.spacefleet.ship.presentation.ship_details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.demo.spacefleet.ship.presentation.ship_details.components.ShipDetails
import com.demo.spacefleet.theme.SpaceFleetTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ShipDetailsRoot(
    shipId: String,
    viewModel: ShipDetailsViewModel,
    onGoBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(shipId) {
        viewModel.loadShip(shipId)
    }

    ShipDetailsScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is ShipDetailsAction.OnGoBackClicked -> onGoBack()
                else -> viewModel.onAction(action)
            }
        }
    )
}

@Composable
fun ShipDetailsScreen(
    state: ShipDetailsState,
    onAction: (ShipDetailsAction) -> Unit,
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing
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
            state.ship?.let {
                ShipDetails(
                    ship = state.ship,
                    isMapVisible = state.isMapVisible,
                    onAction = onAction,
                    contentPadding = innerPadding,
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    SpaceFleetTheme {
        ShipDetailsScreen(
            state = ShipDetailsState(
                isLoading = true
            ),
            onAction = {}
        )
    }
}