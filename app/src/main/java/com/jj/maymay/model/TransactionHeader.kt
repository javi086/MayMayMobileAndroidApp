package com.jj.maymay.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(
    tableName = "transaction_header",
    foreignKeys = [ForeignKey(
        entity = BusinessBudget::class,
        parentColumns = ["id"],
        childColumns = ["budgetId"],
        onDelete = ForeignKey.CASCADE // If budget is deleted, delete transactions too
    )]
)
data class TransactionHeader(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val transactionName: String = "",
    val budgetId: Long = 0,
    val placeName: String = "",
    val date: Long = System.currentTimeMillis(),
    val total: Double? = 0.0
){
    val formattedDate: String
        get() {
            val date = Date(this.date)
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()) //Locale.getDefault for different regions
            return format.format(date)
        }
}

