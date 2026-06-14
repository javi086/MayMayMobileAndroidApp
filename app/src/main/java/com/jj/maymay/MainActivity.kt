package com.jj.maymay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.jj.maymay.data.TransactionRepository
import com.jj.maymay.data.database.AppDatabase
import com.jj.maymay.data.TransactionViewModelFactory
import com.jj.maymay.data.repository.BudgetRepository
import com.jj.maymay.ui.theme.MayMayTheme
import com.jj.maymay.view.navigation.NavGraphController
import com.jj.maymay.viewModel.TransactionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val transactionRepository = TransactionRepository(database.appDao())
        val budgetRepository = BudgetRepository(database.appDao())
        val factory = TransactionViewModelFactory(transactionRepository, budgetRepository = budgetRepository)
        val viewModel = ViewModelProvider(this, factory)[TransactionViewModel::class.java]
        
        enableEdgeToEdge()
        setContent {
            MayMayTheme {
                NavGraphController(viewModel = viewModel)
            }
        }
    }
}
