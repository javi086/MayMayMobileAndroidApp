package com.jj.maymay.viewModel

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jj.maymay.data.TransactionRepository
import com.jj.maymay.data.repository.BudgetRepository
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.TransactionItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TransactionViewModel(
    private val transactionRepository: TransactionRepository,
    private val budgetRepository: BudgetRepository) : ViewModel() {

    val transactions = transactionRepository.allTransactions

    //var initiaBudeget: BusinessBudget by mutableStateOf(null) // Tracking the initial budget
    var activeBudget: BusinessBudget? by mutableStateOf(null) // Tracking the current budget
    var activeHeader: TransactionHeader? by mutableStateOf(null) // Tracking the current transaction
    val activeItems = mutableStateListOf<TransactionItem>() // Tracking the current items



    /*************************
     * Budget
     *************************/

    suspend fun addBudget(budget: BusinessBudget):Long{
        return budgetRepository.addBudget(budget)
    }

    /*************************
    * Transactions
    *************************/

    fun commitFullTransactionToDb(onSuccess: () -> Unit) {
        viewModelScope.launch {
            // 1. Save the budget first to get its ID
            val budgetId = activeBudget?.let { budgetRepository.addBudget(it) } ?: 1L

            // 2. Save the header linked to the budget AND with the final total
            val headerWithData = activeHeader?.copy(
                budgetId = budgetId,
                total = transactionTotal // Use the calculated total
            )
            val headerId = transactionRepository.addTransaction(headerWithData!!)

            // 3. Save all items linked to that header ID
            activeItems.forEach { item ->
                val itemWithId = item.copy(transactionId = headerId)
                transactionRepository.addItem(itemWithId)
            }
            onSuccess()
        }
    }

    suspend fun addTransaction(transaction: TransactionHeader): Long{
           return  transactionRepository.addTransaction(transaction)
    }
    fun startTransaction(header: TransactionHeader, budget: BusinessBudget) {
        activeHeader = header
        activeBudget = budget
        activeItems.clear()
    }


    fun getTransactionsById(id: Long): Flow<TransactionHeader?> {
        return transactionRepository.getTransactionById(id)
    }


    /*************************
     * Items
     *************************/

    fun getItemsForTransactionById(transactionId: Long): Flow<List<TransactionItem?>>{
        return transactionRepository.getItemsForTransaction(transactionId)
    }
    fun addItem(item: TransactionItem) {
        activeItems.add(item)
    }
    //suspend fun addItemsPerTransaction(items: List<TransactionItem>)

    val transactionTotal by derivedStateOf {
        activeItems.sumOf { it.quantity * it.pricePerUnit }
    }
}
