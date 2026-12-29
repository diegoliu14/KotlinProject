package com.example.kotlinproject.coins.domain

import com.example.kotlinproject.coins.data.mapper.toPriceModel
import com.example.kotlinproject.coins.domain.api.CoinsRemoteDataSource
import com.example.kotlinproject.coins.domain.model.PriceModel
import com.example.kotlinproject.core.domain.DataError
import com.example.kotlinproject.core.domain.Result
import com.example.kotlinproject.core.domain.map

class GetCoinPriceHistoryUseCase(
    private val client: CoinsRemoteDataSource,
) {

    suspend fun execute(coinId: String): Result<List<PriceModel>, DataError.Remote> {
        return client.getPriceHistory(coinId).map { dto ->
            dto.data.history.map { it.toPriceModel() }
        }
    }
}