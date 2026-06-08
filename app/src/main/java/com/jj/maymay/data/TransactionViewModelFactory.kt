package com.jj.maymay.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jj.maymay.data.repository.BudgetRepository
import com.jj.maymay.viewModel.TransactionViewModel


// This class allow me to prepare the Dao automatically everytime the TransactionModel called. The Dao is used by TransactionModel.
class TransactionViewModelFactory(private val transactionRepository: TransactionRepository, private val budgetRepository: BudgetRepository ) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T { // The system calls this 'create' method when it needs the ViewModel
        if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) { // Check for the TransactionModel specifically
            @Suppress("UNCHECKED_CAST")
            return TransactionViewModel(transactionRepository, budgetRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class") // If someone asks for a different ViewModel, throw and error
    }
}