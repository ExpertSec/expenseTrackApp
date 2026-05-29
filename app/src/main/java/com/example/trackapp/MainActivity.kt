// MainActivity.kt
package com.example.trackapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.trackapp.presentation.ui.ExpenseTrackerApp
import com.example.trackapp.presentation.ui.theme.ExpenseTrackerTheme
import com.example.trackapp.presentation.viewmodel.TransactionViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: TransactionViewModel = hiltViewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()

            ExpenseTrackerTheme(darkTheme = isDarkMode) {
                ExpenseTrackerApp(viewModel = viewModel)
            }
        }
    }
}