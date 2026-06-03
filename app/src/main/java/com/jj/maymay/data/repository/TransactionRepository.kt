package com.jj.maymay.data

import com.jj.maymay.data.dao.AppDao
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.TransactionItem
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val dao: AppDao) {

    /*************************
     * Budget
     *************************/



    /*************************
     * Transactions
     *************************/

    val allTransactions: Flow<List<TransactionHeader>> = dao.getAllTransactions()

    fun getTransactionById(id: Long): Flow<TransactionHeader?> {
        return dao.getTransactionById(id)
    }
    suspend fun addTransaction(header: TransactionHeader): Long {
        return dao.insertTransaction(header)
    }


    /*************************
     * Itemas
     *************************/
    fun getItemsForTransaction(transactionId: Long): Flow<List<TransactionItem>> {
        return dao.getItemsForTransactionById(transactionId)
    }

    suspend fun addItem(item: TransactionItem) {
        dao.insertTransactionItem(item)
    }
}