package com.example.kotlinproject.coins.domain.model

import com.example.kotlinproject.core.domain.coin.Coin

data class CoinModel(
    val coin: Coin,
    val price: Double,
    val change: Double,
)