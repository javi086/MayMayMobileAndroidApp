package com.jj.maymay.view

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jj.maymay.model.Category
import com.jj.maymay.model.Transaction
import com.jj.maymay.view.components.CategoryDropdown
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.viewModel.TransactionViewModel
import com.jj.maymay.model.TransactionFormState

@Composable
fun InputScreen(viewModel: TransactionViewModel) {
    var formState by remember { mutableStateOf(TransactionFormState()) }

    Column(modifier = Modifier.padding(16.dp)) {
        FormTextField(
            label = "Article Name",
            value = formState.articleName,
            onValueChange = { formState = formState.copy(articleName = it) }
        )

        // Category Dropdown
        CategoryDropdown(
            selectedCategory = formState.category,
            onCategorySelected = { formState = formState.copy(category = it) }
        )

        Button(onClick = {
            val newTransaction = Transaction(
                transactionName = formState.transactionName,
                placeName = formState.placeName,
                articleName = formState.articleName,
                category = formState.category.name,
                unitType = formState.unitType,
                quantity = formState.quantity.toDoubleOrNull() ?: 0.0,
                pricePerUnit = formState.price.toDoubleOrNull() ?: 0.0,
                subtotal = (formState.price.toDoubleOrNull() ?: 0.0) * (formState.quantity.toDoubleOrNull() ?: 1.0),
                date = System.currentTimeMillis(),
            )
        }) {
            Text("Save")
        }
    }
}