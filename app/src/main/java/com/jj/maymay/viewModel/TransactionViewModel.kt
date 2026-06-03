package com.jj.maymay.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jj.maymay.data.TransactionRepository
import com.jj.maymay.data.dao.AppDao
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.TransactionItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TransactionViewModel(private val repository: TransactionRepository) : ViewModel() {

    val transactions = repository.allTransactions

    /*************************
     * Budget
     *************************/

    suspend fun addBudget(budget: BusinessBudget){
    }

    /*************************
    * Transactions
    *************************/

    suspend fun addTransaction(transaction: TransactionHeader): Long{
           return  repository.addTransaction(transaction)
    }

    fun getTransactionsById(id: Long): Flow<TransactionHeader?> {
        return repository.getTransactionById(id)
    }


    /*************************
     * Items
     *************************/

    fun getItemsForTransactionById(transactionId: Long): Flow<List<TransactionItem?>>{
        return repository.getItemsForTransaction(transactionId)
    }


}
