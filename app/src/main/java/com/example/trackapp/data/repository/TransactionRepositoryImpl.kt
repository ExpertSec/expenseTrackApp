// data/repository/TransactionRepositoryImpl.kt
package com.example.trackapp.data.repository

import com.example.trackapp.data.local.dao.TransactionDao
import com.example.trackapp.data.local.entity.toDomain
import com.example.trackapp.data.local.entity.toEntity
import com.example.trackapp.domain.model.Category
import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.model.TransactionType
import com.example.trackapp.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val dao: TransactionDao
) : TransactionRepository {

    override fun getAllTransactions(): Flow<List<Transaction>> =
        dao.getAllTransactions().map { list -> list.map { it.toDomain() } }

    override fun getTransactionsByMonth(month: Int, year: Int): Flow<List<Transaction>> =
        dao.getTransactionsByMonth(month, year.toString()).map { list -> list.map { it.toDomain() } }

    override fun searchTransactions(query: String): Flow<List<Transaction>> =
        dao.searchTransactions(query).map { list -> list.map { it.toDomain() } }

    override fun getTransactionsByCategory(category: Category): Flow<List<Transaction>> =
        dao.getTransactionsByCategory(category.name).map { list -> list.map { it.toDomain() } }

    override fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> =
        dao.getTransactionsByType(type.name).map { list -> list.map { it.toDomain() } }

    override suspend fun getTransactionById(id: Long): Transaction? =
        dao.getTransactionById(id)?.toDomain()

    override suspend fun insertTransaction(transaction: Transaction): Long =
        dao.insertTransaction(transaction.toEntity())

    override suspend fun updateTransaction(transaction: Transaction) =
        dao.updateTransaction(transaction.toEntity())

    override suspend fun deleteTransaction(transaction: Transaction) =
        dao.deleteTransaction(transaction.toEntity())

    override fun getTotalByTypeAndMonth(type: TransactionType, month: Int, year: Int): Flow<Double?> =
        dao.getTotalByTypeAndMonth(type.name, month, year.toString())
}