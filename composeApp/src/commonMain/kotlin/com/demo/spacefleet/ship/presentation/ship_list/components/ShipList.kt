package com.demo.spacefleet.ship.presentation.ship_list.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.demo.spacefleet.ship.domain.Ship
import com.demo.spacefleet.ship.presentation.ship_list.testShips
import com.demo.spacefleet.theme.SpaceFleetTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ShipList(
    ships: List<Ship>,
    onShipClick: (Ship) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    scrollState: LazyListState = rememberLazyListState()
) {
    LazyColumn(
        modifier = modifier,
        state = scrollState,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = contentPadding
    ) {
        items(
            items = ships,
            key = { it.id }
        ) { ship ->
            ShipListItem(
                ship = ship,
                onClick = { onShipClick(ship) },
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            )
        }
    }
}

@Preview
@Composable
private fun ShipListPreview() {
    SpaceFleetTheme(useDarkTheme = false) {
        ShipList(
            ships = testShips,
            onShipClick = {}
        )
    }
}