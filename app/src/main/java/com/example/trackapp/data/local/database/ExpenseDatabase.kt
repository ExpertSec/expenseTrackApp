// data/local/database/ExpenseDatabase.kt
package com.example.trackapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.trackapp.data.local.dao.TransactionDao
import com.example.trackapp.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ExpenseDatabase : RoomDatabase() {
    abstract val transactionDao: TransactionDao

    companion object {
        const val DATABASE_NAME = "expense_tracker.db"
    }
}