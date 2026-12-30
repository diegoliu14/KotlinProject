package com.example.kotlinproject.trade.presentation.mapper

import com.example.kotlinproject.core.domain.coin.Coin
import com.example.kotlinproject.trade.presentation.common.UiTradeCoinItem

fun UiTradeCoinItem.toCoin() = Coin(
    id = id,
    name = name,
    symbol = symbol,
    iconUrl = iconUrl,
)