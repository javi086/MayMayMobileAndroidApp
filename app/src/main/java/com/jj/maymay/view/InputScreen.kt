package com.jj.maymay.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jj.maymay.model.Category
import com.jj.maymay.model.Transaction
import com.jj.maymay.view.components.CategoryDropdown
import com.jj.maymay.viewModel.TransactionViewModel

@Composable
fun InputScreen(viewModel: TransactionViewModel){
    val transactionName by remember { mutableStateOf("") }
    var articleName by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var placeName by remember { mutableStateOf("") }
    var currentCategory by remember { mutableStateOf(Category.OTHER) }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = transactionName,
            onValueChange = { articleName = it },
            label = { Text("Transaction Name") }
        )
        OutlinedTextField(
            value = articleName,
            onValueChange = { articleName = it },
            label = { Text("Article Name") }
        )
        OutlinedTextField(
            value = price,
            onValueChange =  { price = it },
            label = { Text("Price") }
        )

        OutlinedTextField(
            value = placeName,
            onValueChange = { placeName = it },
            label = { Text("Name of the place") }
        )

        CategoryDropdown(
            selectedCategory = currentCategory,
            onCategorySelected = { newCategory -> currentCategory = newCategory }
        )

        Button(onClick = {
            val newTransaction = Transaction(
                budgetId = 1, // Hardcoded for MVP
                transactionName = transactionName,
                placeName = "Store", // Simplified for now
                articleName = articleName,
                category = currentCategory.name,
                unitType = "unit",
                quantity = 1.0,
                pricePerUnit = price.toDoubleOrNull() ?: 0.0,
                subtotal = price.toDoubleOrNull() ?: 0.0,
                date = System.currentTimeMillis()
            )
            viewModel.addTransaction(newTransaction)
        }) {
            Text("Save Expense")
        }
    }

    }
