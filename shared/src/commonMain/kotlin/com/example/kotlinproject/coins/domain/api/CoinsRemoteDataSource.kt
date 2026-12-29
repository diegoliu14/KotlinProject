package com.example.kotlinproject.coins.domain.api

import com.example.kotlinproject.coins.data.remote.dto.CoinDetailsResponseDto
import com.example.kotlinproject.coins.data.remote.dto.CoinPriceHistoryResponseDto
import com.example.kotlinproject.coins.data.remote.dto.CoinsResponseDto
import com.example.kotlinproject.core.domain.DataError
import com.example.kotlinproject.core.domain.Result

interface CoinsRemoteDataSource {

    suspend fun getListOfCoins(): Result<CoinsResponseDto, DataError.Remote>

    suspend fun getPriceHistory(coinId: String): Result<CoinPriceHistoryResponseDto, DataError.Remote>

    suspend fun getCoinById(coinId: String): Result<CoinDetailsResponseDto, DataError.Remote>
}