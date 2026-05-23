package com.jj.maymay.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jj.maymay.data.AppDao
import com.jj.maymay.model.Transaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TransactionViewModel(private val dao: AppDao) : ViewModel() {


    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions
    init {
        loadTransactions() // Loading the data as soon as the ViewModel is created
    }

    private fun loadTransactions(){
        viewModelScope.launch{
            dao.getAllTransactions().collect { list ->
                _transactions.value = list
            }
        }
    }

    fun  addTransaction(transaction: Transaction){
        viewModelScope.launch{
            dao.insertTransaction(transaction)
        }
    }
}
