package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(
    tableName = "transaction_items",
    foreignKeys = [ForeignKey(
        entity = TransactionHeader::class,
        parentColumns = ["id"],
        childColumns = ["transactionId"],
        onDelete = ForeignKey.CASCADE // If transaction header is deleted, delete items too
    )]
)
data class TransactionItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemName: String = "",
    val transactionId: Long = 1,
    val category: String = "",
    val unitType: String = "",
    val quantity: Double = 0.0,
    val pricePerUnit: Double = 0.0,
    val subtotal: Double = 0.0
)