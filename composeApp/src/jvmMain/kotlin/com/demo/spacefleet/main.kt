package com.demo.spacefleet

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.demo.spacefleet.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "SpaceFleet",
        ) {
            App()
        }
    }
}