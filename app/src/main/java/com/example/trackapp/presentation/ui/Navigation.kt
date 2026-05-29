package com.example.trackapp.presentation.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Statistics : Screen("statistics")
    object AddEdit : Screen("add_edit?transactionId={transactionId}") {
        fun createRoute(id: Long? = null) = if (id != null) "add_edit?transactionId=$id" else "add_edit"
    }
    object Search : Screen("search")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Beranda", Icons.Default.Home),
    BottomNavItem(Screen.Statistics, "Statistik", Icons.Default.BarChart),
    BottomNavItem(Screen.Search, "Cari", Icons.Default.Search)
)