package com.demo.spacefleet

import androidx.compose.runtime.Composable
import com.demo.spacefleet.navigation.NavigationRoot
import com.demo.spacefleet.theme.SpaceFleetTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    SpaceFleetTheme {
        NavigationRoot()
    }
}