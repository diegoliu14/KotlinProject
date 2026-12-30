package com.example.kotlinproject

import androidx.compose.ui.window.ComposeUIViewController
import com.example.kotlinproject.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }