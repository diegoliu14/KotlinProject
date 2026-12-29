package com.example.kotlinproject.coins.domain

import com.example.kotlinproject.coins.data.mapper.toCoinModel
import com.example.kotlinproject.coins.domain.api.CoinsRemoteDataSource
import com.example.kotlinproject.coins.domain.model.CoinModel
import com.example.kotlinproject.core.domain.DataError
import com.example.kotlinproject.core.domain.Result
import com.example.kotlinproject.core.domain.map

class GetCoinDetailsUseCase(
    private val client: CoinsRemoteDataSource,
) {

    suspend fun execute(coinId: String): Result<CoinModel, DataError.Remote> {
        return client.getCoinById(coinId).map { dto ->
            dto.data.coin.toCoinModel()
        }
    }
}