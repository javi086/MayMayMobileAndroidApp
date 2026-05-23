package com.jj.maymay.data
import androidx.room.*
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    // --- Budget Operations ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBudget(budget: BusinessBudget)

    @Query("SELECT * FROM budget_table WHERE id = 1")
    fun getBudget(): Flow<BusinessBudget>

    // --- Transaction Operations ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTransaction(transaction: Transaction)

    @Query("SELECT * FROM transaction_table ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    @Delete
    suspend fun deleteTransaction(transaction: Transaction)
}