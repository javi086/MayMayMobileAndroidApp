package com.jj.maymay.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.TransactionItem
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    /************************************
    *       Budget Operations
    ************************************/
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertBudget(budget: BusinessBudget): Long

    @Query("SELECT * FROM budget_table WHERE id = :id")
    fun getBudget(id: Long): Flow<BusinessBudget>

    /************************************
     *  Transaction Header Operations
     ************************************/
    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun insertTransaction(transaction: TransactionHeader):Long

    @Query("SELECT * FROM transaction_header ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionHeader>>

    @Delete
    suspend fun deleteTransaction(transaction: TransactionHeader)

    @Query("SELECT * FROM transaction_header WHERE id = :id")
    fun getTransactionById(id: Long): Flow<TransactionHeader?>


    /************************************
     *  Transaction Item Operations
     ************************************/

    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun insertTransactionItem(item: TransactionItem)

    @Query("SELECT * FROM transaction_items WHERE transactionId = :transactionId")
    fun getItemsForTransactionById(transactionId: Long): Flow<List<TransactionItem>>

    @Delete
    suspend fun deleteTransactionItem(item: TransactionItem)

}