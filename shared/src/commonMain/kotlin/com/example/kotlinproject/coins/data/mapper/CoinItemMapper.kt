package com.example.kotlinproject.coins.data.mapper

import com.example.kotlinproject.coins.data.remote.dto.CoinItemDto
import com.example.kotlinproject.coins.data.remote.dto.CoinPriceDto
import com.example.kotlinproject.coins.domain.model.CoinModel
import com.example.kotlinproject.coins.domain.model.PriceModel
import com.example.kotlinproject.core.domain.coin.Coin

fun CoinItemDto.toCoinModel() = CoinModel(
    coin = Coin(
        id = uuid,
        name = name,
        symbol = symbol,
        iconUrl = iconUrl,
    ),
    price = price,
    change = change,
)

fun CoinPriceDto.toPriceModel() = PriceModel(
    price = price ?: 0.0,
    timestamp = timestamp,
)