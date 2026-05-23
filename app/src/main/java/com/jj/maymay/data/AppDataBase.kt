package com.jj.maymay.data
import androidx.room.Database
import androidx.room.RoomDatabase
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.Transaction

@Database(entities = [BusinessBudget::class, Transaction::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao
}