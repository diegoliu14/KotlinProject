package com.example.kotlinproject

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlinproject.portfolio.presentation.PortfolioScreen

@Composable
@Preview
fun App() {
    PortfolioScreen(
        onCoinItemClicked = {},
        onDiscoverCoinsClicked = {}
    )
}