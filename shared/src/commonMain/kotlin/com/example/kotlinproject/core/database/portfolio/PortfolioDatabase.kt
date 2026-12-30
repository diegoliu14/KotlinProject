package com.example.kotlinproject.core.database.portfolio

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.kotlinproject.portfolio.data.local.PortfolioCoinEntity
import com.example.kotlinproject.portfolio.data.local.PortfolioDao
import com.example.kotlinproject.portfolio.data.local.UserBalanceDao
import com.example.kotlinproject.portfolio.data.local.UserBalanceEntity

@ConstructedBy(PortfolioDatabaseCreator::class)
@Database(entities = [PortfolioCoinEntity::class, UserBalanceEntity::class], version = 1)
abstract class PortfolioDatabase: RoomDatabase() {
    abstract fun portfolioDao(): PortfolioDao
    abstract fun userBalanceDao(): UserBalanceDao
}