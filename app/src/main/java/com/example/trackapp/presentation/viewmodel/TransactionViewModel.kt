// presentation/viewmodel/TransactionViewModel.kt
package com.example.trackapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trackapp.domain.model.*
import com.example.trackapp.domain.usecase.TransactionUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val useCases: TransactionUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(TransactionUiState())
    val uiState: StateFlow<TransactionUiState> = _uiState.asStateFlow()

    private val _selectedMonth = MutableStateFlow(LocalDate.now().monthValue)
    private val _selectedYear = MutableStateFlow(LocalDate.now().year)
    private val _searchQuery = MutableStateFlow("")
    private val _isDarkMode = MutableStateFlow(false)

    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    val selectedMonth: StateFlow<Int> = _selectedMonth.asStateFlow()
    val selectedYear: StateFlow<Int> = _selectedYear.asStateFlow()

    val transactions: StateFlow<List<Transaction>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                combine(_selectedMonth, _selectedYear) { month, year ->
                    Pair(month, year)
                }.flatMapLatest { (month, year) ->
                    useCases.getTransactionsByMonth(month, year)
                }
            } else {
                useCases.searchTransactions(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val monthSummary: StateFlow<MonthSummary> =
        combine(_selectedMonth, _selectedYear) { month, year ->
            Pair(month, year)
        }.flatMapLatest { (month, year) ->
            useCases.getMonthSummary(month, year)
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            MonthSummary(LocalDate.now().monthValue, LocalDate.now().year, 0.0, 0.0)
        )

    val categorySummary: StateFlow<List<CategorySummary>> =
        combine(_selectedMonth, _selectedYear) { month, year ->
            Pair(month, year)
        }.flatMapLatest { (month, year) ->
            useCases.getCategorySummary(month, year)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // ─── Actions ────────────────────────────────────────────────────────────

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onMonthChange(month: Int, year: Int) {
        _selectedMonth.value = month
        _selectedYear.value = year
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    /** Dipakai oleh AddEditScreen untuk load data saat edit mode */
    suspend fun getTransactionById(id: Long): Transaction? =
        useCases.getTransactionById(id)

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            val result = useCases.addTransaction(transaction)
            result.onFailure { e ->
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            val result = useCases.updateTransaction(transaction)
            result.onFailure { e ->
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            useCases.deleteTransaction(transaction)
            _uiState.update {
                it.copy(deletedTransaction = transaction, showUndoSnackbar = true)
            }
        }
    }

    fun undoDelete() {
        viewModelScope.launch {
            _uiState.value.deletedTransaction?.let { tx ->
                useCases.addTransaction(tx)
                _uiState.update { it.copy(deletedTransaction = null, showUndoSnackbar = false) }
            }
        }
    }

    fun dismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun dismissSnackbar() {
        _uiState.update { it.copy(showUndoSnackbar = false) }
    }
}

data class TransactionUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val deletedTransaction: Transaction? = null,
    val showUndoSnackbar: Boolean = false
)