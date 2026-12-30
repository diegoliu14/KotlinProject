package com.example.kotlinproject.di

import androidx.room.RoomDatabase
import com.example.kotlinproject.coins.data.remote.impl.KtorCoinsRemoteDataSource
import com.example.kotlinproject.coins.domain.GetCoinDetailsUseCase
import com.example.kotlinproject.coins.domain.GetCoinPriceHistoryUseCase
import com.example.kotlinproject.coins.domain.GetCoinsListUseCase
import com.example.kotlinproject.coins.domain.api.CoinsRemoteDataSource
import com.example.kotlinproject.coins.presentation.CoinsListViewModel
import com.example.kotlinproject.core.database.portfolio.PortfolioDatabase
import com.example.kotlinproject.core.database.portfolio.getPortfolioDatabase
import com.example.kotlinproject.core.network.HttpClientFactory
import com.example.kotlinproject.portfolio.data.PortfolioRepositoryImpl
import com.example.kotlinproject.portfolio.domain.PortfolioRepository
import com.example.kotlinproject.portfolio.presentation.PortfolioViewModel
import com.example.kotlinproject.trade.domain.BuyCoinUseCase
import com.example.kotlinproject.trade.domain.SellCoinUseCase
import io.ktor.client.HttpClient
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module
import kotlin.coroutines.EmptyCoroutineContext.get

fun initKoin(config: KoinAppDeclaration? = null) =
    startKoin {
        config?.invoke(this)
        modules(
            sharedModule,
            platformModule,
        )
    }


expect val platformModule: Module

val sharedModule = module {

    // core
    single<HttpClient> { HttpClientFactory.create(get()) }

    // portfolio
    single {
        getPortfolioDatabase(get<RoomDatabase.Builder<PortfolioDatabase>>())
    }
    singleOf(::PortfolioRepositoryImpl).bind<PortfolioRepository>()
    single { get<PortfolioDatabase>().portfolioDao() }
    single { get<PortfolioDatabase>().userBalanceDao() }
    viewModel { PortfolioViewModel(get()) }

    // coins list
    viewModel { CoinsListViewModel(get(), get()) }
    singleOf(::GetCoinsListUseCase)
    singleOf(::KtorCoinsRemoteDataSource).bind<CoinsRemoteDataSource>()
    singleOf(::GetCoinDetailsUseCase)
    singleOf(::GetCoinPriceHistoryUseCase)

    // trade
    singleOf(::BuyCoinUseCase)
    singleOf(::SellCoinUseCase)

}