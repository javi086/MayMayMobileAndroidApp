package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budget_table")
data class BusinessBudget(
    @PrimaryKey (autoGenerate = true)
    val id: Long = 0, 
    val initialBudgetAmount: Double,
    val description: String // This will be the name assigned to the budget such as "Monthly Market Supplies"
)
