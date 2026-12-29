package com.example.kotlinproject.coins.domain

import com.example.kotlinproject.coins.data.mapper.toCoinModel
import com.example.kotlinproject.coins.domain.api.CoinsRemoteDataSource
import com.example.kotlinproject.coins.domain.model.CoinModel
import com.example.kotlinproject.core.domain.DataError
import com.example.kotlinproject.core.domain.Result
import com.example.kotlinproject.core.domain.map

class GetCoinsListUseCase(
    private val client: CoinsRemoteDataSource,
) {

    suspend fun execute(): Result<List<CoinModel>, DataError.Remote> {
        return client.getListOfCoins().map { dto ->
            dto.data.coins.map { it.toCoinModel() }
        }
    }
}