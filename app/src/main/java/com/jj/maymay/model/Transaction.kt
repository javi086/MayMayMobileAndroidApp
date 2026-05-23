package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "transaction_table",
    foreignKeys = [ForeignKey(
        entity = BusinessBudget::class,
        parentColumns = ["id"],
        childColumns = ["budgetId"],
        onDelete = ForeignKey.CASCADE // If budget is deleted, delete transactions too
    )]
)
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val budgetId: Long,
    val placeName: String,
    val articleName: String,
    val category: String,
    val unitType: String,
    val quantity: Double,
    val pricePerUnit: Double,
    val subtotal: Double,
    val date: Long
)