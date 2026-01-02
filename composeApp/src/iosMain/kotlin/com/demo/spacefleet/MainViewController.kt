package com.demo.spacefleet

import androidx.compose.ui.window.ComposeUIViewController
import com.demo.spacefleet.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }