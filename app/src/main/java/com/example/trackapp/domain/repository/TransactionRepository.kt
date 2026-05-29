// domain/repository/TransactionRepository.kt
package com.example.trackapp.domain.repository

import com.example.trackapp.domain.model.Category
import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getAllTransactions(): Flow<List<Transaction>>
    fun getTransactionsByMonth(month: Int, year: Int): Flow<List<Transaction>>
    fun searchTransactions(query: String): Flow<List<Transaction>>
    fun getTransactionsByCategory(category: Category): Flow<List<Transaction>>
    fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>>
    suspend fun getTransactionById(id: Long): Transaction?
    suspend fun insertTransaction(transaction: Transaction): Long
    suspend fun updateTransaction(transaction: Transaction)
    suspend fun deleteTransaction(transaction: Transaction)
    fun getTotalByTypeAndMonth(type: TransactionType, month: Int, year: Int): Flow<Double?>
}