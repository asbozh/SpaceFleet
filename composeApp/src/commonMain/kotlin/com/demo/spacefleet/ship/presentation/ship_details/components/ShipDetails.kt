package com.demo.spacefleet.ship.presentation.ship_details.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.demo.spacefleet.ship.domain.Ship
import com.demo.spacefleet.ship.presentation.components.ShipImage
import com.demo.spacefleet.ship.presentation.ship_details.ShipDetailsAction
import com.demo.spacefleet.theme.SpaceFleetTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ShipDetails(
    ship: Ship,
    isMapVisible: Boolean,
    onAction: (ShipDetailsAction) -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier,
) {
    val hasLocation = ship.latitude != null && ship.latitude != 0.0
            && ship.longitude != null && ship.longitude != 0.0

    Box(
        modifier = modifier
    ) {
        BoxWithConstraints {
            val scrollState = rememberScrollState()
            val imageHeight = this.maxHeight * 0.35f

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(imageHeight)
                ) {
                    ShipImage(
                        url = ship.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(
                            top = 16.dp,
                            start = contentPadding.calculateStartPadding(LocalLayoutDirection.current),
                            end = contentPadding.calculateEndPadding(LocalLayoutDirection.current),
                            bottom = contentPadding.calculateBottomPadding() + 16.dp
                        ),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = ship.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = ship.type,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center
                    )
                    if (hasLocation) {
                        AnimatedVisibility(
                            visible = !isMapVisible,
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            Button(
                                onClick = { onAction(ShipDetailsAction.OnShowMapClicked) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Show Location")
                            }
                        }
                        AnimatedVisibility(
                            visible = isMapVisible,
                            enter = fadeIn(tween(600)) + expandVertically(tween(600))
                        ) {
                            ShipMap(
                                latitude = ship.latitude,
                                longitude = ship.longitude,
                                shipName = ship.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        }
                    } else {
                        Text(
                            text = "Location data unavailable",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        IconButton(
            onClick = { onAction(ShipDetailsAction.OnGoBackClicked) },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(
                    top = contentPadding.calculateTopPadding() + 16.dp,
                    start = contentPadding.calculateStartPadding(LocalLayoutDirection.current) + 16.dp
                )
                .background(
                    MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                    CircleShape
                )
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview
@Composable
fun Preview() {
    SpaceFleetTheme(useDarkTheme = true) {
        ShipDetails(
            ship = Ship(
                id = "preview_1",
                name = "American Champion",
                type = "Autonomous Spaceport Drone Ship",
                imageUrl = "https://i.imgur.com/28dCx6G.jpg",
                latitude = 33.7292,
                longitude = -118.2620
            ),
            isMapVisible = false,
            onAction = {},
            modifier = Modifier
        )
    }
}