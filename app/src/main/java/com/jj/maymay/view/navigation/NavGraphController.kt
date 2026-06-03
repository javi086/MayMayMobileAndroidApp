package com.jj.maymay.view.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jj.maymay.view.screens.HistoryScreen
import com.jj.maymay.view.screens.NewTransactionScreen
import com.jj.maymay.view.screens.AddItemScreen
import com.jj.maymay.view.screens.HomeScreen
import com.jj.maymay.viewModel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraphController(viewModel: TransactionViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = Routes.HOME_SCREEN
    ) {
        composable(Routes.HOME_SCREEN){
            HomeScreen(viewModel, navController)
        }
        composable(Routes.HISTORY_SCREEN) {
            HistoryScreen(viewModel, navController, onTransactionClick = { id ->
                navController.navigate(Routes.TRANSACTION_DETAIL_SCREEN + "/$id")
            })
        }
        composable(Routes.TRANSACTION_DETAIL_SCREEN + "/{transactionId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("transactionId")?.toLong() ?: 0L
            AddItemScreen(id, viewModel, navController)
        }    }
}