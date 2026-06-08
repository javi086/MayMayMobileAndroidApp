package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budget_table")
data class BusinessBudget(
    @PrimaryKey (autoGenerate = true)
    val id: Long = 0, 
    val initialBudgetAmount: Double = 0.0
)
