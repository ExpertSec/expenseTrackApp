// di/AppModule.kt
package com.example.trackapp.di

import android.content.Context
import androidx.room.Room
import com.example.trackapp.data.local.dao.TransactionDao
import com.example.trackapp.data.local.database.ExpenseDatabase
import com.example.trackapp.data.repository.TransactionRepositoryImpl
import com.example.trackapp.domain.repository.TransactionRepository
import com.example.trackapp.domain.usecase.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideExpenseDatabase(@ApplicationContext context: Context): ExpenseDatabase =
        Room.databaseBuilder(
            context,
            ExpenseDatabase::class.java,
            ExpenseDatabase.DATABASE_NAME
        ).build()

    @Provides                              // ← ini yang kurang sebelumnya
    @Singleton
    fun provideTransactionDao(db: ExpenseDatabase): TransactionDao = db.transactionDao

    @Provides
    @Singleton
    fun provideTransactionUseCases(repository: TransactionRepository): TransactionUseCases =
        TransactionUseCases(
            getAllTransactions = GetAllTransactionsUseCase(repository),
            getTransactionsByMonth = GetTransactionsByMonthUseCase(repository),
            searchTransactions = SearchTransactionsUseCase(repository),
            getTransactionById = GetTransactionByIdUseCase(repository),
            addTransaction = AddTransactionUseCase(repository),
            updateTransaction = UpdateTransactionUseCase(repository),
            deleteTransaction = DeleteTransactionUseCase(repository),
            getMonthSummary = GetMonthSummaryUseCase(repository),
            getCategorySummary = GetCategorySummaryUseCase(repository)
        )
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        impl: TransactionRepositoryImpl
    ): TransactionRepository
}