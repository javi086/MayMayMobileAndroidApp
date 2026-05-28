package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budget_table")
data class BusinessBudget(
    @PrimaryKey val id: Long = 1, // For MVP, I only need one main budget
    val initialBudgetAmount: Double,
    val description: String // This will be the name assigned to the budget such as "Monthly Market Supplies"
)
