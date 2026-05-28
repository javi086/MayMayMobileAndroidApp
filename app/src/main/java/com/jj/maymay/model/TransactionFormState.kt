package com.jj.maymay.model

data class TransactionFormState(
    val transactionName: String = "",
    val placeName: String = "",
    val articleName: String = "",
    val category: Category = Category.OTHER,
    val unitType: String = "",
    val quantity: String = "",
    val price: String = ""
)