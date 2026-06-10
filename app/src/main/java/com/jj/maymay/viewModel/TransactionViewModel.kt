package com.jj.maymay.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jj.maymay.data.TransactionRepository
import com.jj.maymay.data.repository.BudgetRepository
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.TransactionItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TransactionViewModel(
    private val transactionRepository: TransactionRepository,
    private val budgetRepository: BudgetRepository) : ViewModel() {

    val transactions = transactionRepository.allTransactions

    private val _activeBudget = MutableStateFlow<BusinessBudget?>(null)
    val activeBudget: StateFlow<BusinessBudget?> = _activeBudget.asStateFlow()

    private val _activeHeader = MutableStateFlow<TransactionHeader?>(null)
    val activeHeader: StateFlow<TransactionHeader?> = _activeHeader.asStateFlow()

    private val _activeItems = MutableStateFlow<List<TransactionItem>>(emptyList())
    val activeItems: StateFlow<List<TransactionItem>> = _activeItems.asStateFlow()

    //val activeItems = mutableStateListOf<TransactionItem>() // Tracking the current items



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
            val budgetId = _activeBudget.value?.let { budgetRepository.addBudget(it) } ?: 1L

            // 2. Save the header linked to the budget AND with the final total
            val items = _activeItems.value
            val headerWithData = _activeHeader.value?.copy(
                budgetId = budgetId,
                total = items.sumOf { it.subtotal }
            )
            val headerId = transactionRepository.addTransaction(headerWithData!!)

            // 3. Save all items linked to that header ID
            items.forEach { item ->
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
        _activeHeader.value = header
        _activeBudget.value = budget
        _activeItems.value = emptyList()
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
    fun addItemToTheList(item: TransactionItem) {
        _activeItems.update { currentList -> currentList + item }
    }
    fun removeItemFromTheList(item: TransactionItem) {
        _activeItems.update { currentList -> currentList - item }
    }

    fun updateItem(updatedItem: TransactionItem) {
        _activeItems.update { currentList ->
            currentList.map { item ->
                if (item.id == updatedItem.id) updatedItem else item
            }
        }
    }

    val transactionTotal: StateFlow<Double> = activeItems
        .map { items -> items.sumOf { it.subtotal } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )
}
