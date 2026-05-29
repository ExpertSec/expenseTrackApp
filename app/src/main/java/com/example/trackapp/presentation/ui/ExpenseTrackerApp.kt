// presentation/ui/ExpenseTrackerApp.kt
package com.example.trackapp.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.trackapp.presentation.ui.screens.*
import com.example.trackapp.presentation.viewmodel.TransactionViewModel

@Composable
fun ExpenseTrackerApp(viewModel: TransactionViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Hide bottom bar on Add/Edit screen
    val showBottomBar = currentDestination?.route?.startsWith("add_edit") == false

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = {
                                Text(
                                    item.label,
                                    fontWeight = if (currentDestination?.hierarchy?.any { it.route == item.screen.route } == true)
                                        FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            selected = currentDestination?.hierarchy?.any { it.route == item.screen.route } == true,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onAddTransaction = { navController.navigate(Screen.AddEdit.createRoute()) },
                    onEditTransaction = { id -> navController.navigate(Screen.AddEdit.createRoute(id)) },
                    viewModel = viewModel
                )
            }
            composable(Screen.Statistics.route) {
                StatisticsScreen(viewModel = viewModel)
            }
            composable(Screen.Search.route) {
                SearchScreen(
                    onEditTransaction = { id -> navController.navigate(Screen.AddEdit.createRoute(id)) },
                    viewModel = viewModel
                )
            }
            composable(Screen.AddEdit.route) { backStackEntry ->
                val transactionIdStr = backStackEntry.arguments?.getString("transactionId")
                val transactionId = transactionIdStr?.toLongOrNull()
                AddEditTransactionScreen(
                    transactionId = transactionId,
                    onNavigateBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }
        }
    }
}