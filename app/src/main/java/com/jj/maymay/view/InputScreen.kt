package com.jj.maymay.view

import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

import com.jj.maymay.model.Transaction
import com.jj.maymay.view.components.CategoryDropdown
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.viewModel.TransactionViewModel
import com.jj.maymay.model.TransactionFormState

@Composable
fun InputScreen(viewModel: TransactionViewModel) {
    var formState by remember { mutableStateOf(TransactionFormState()) }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .imePadding() //Calculate space for keyboard
            .verticalScroll(scrollState)
    ){
        FormTextField(
            label = "Transaction Name",
            value = formState.transactionName,
            onValueChange = { formState = formState.copy(transactionName = it) }
        )
        FormTextField(
            label = "Place Name",
            value = formState.placeName,
            onValueChange = { formState = formState.copy(placeName = it) }
        )
        FormTextField(
            label = "Article Name",
            value = formState.articleName,
            onValueChange = { formState = formState.copy(articleName = it) }
        )
        // Category Dropdown
        CategoryDropdown(
            selectedCategory = formState.category,
            onCategorySelected = { formState = formState.copy(category = it) },
            modifier = Modifier.fillMaxWidth()
        )
        FormTextField(
            label = "Unit type",
            value = formState.unitType,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { formState = formState.copy(unitType = it) }
        )
        FormTextField(
            label = "Quantity",
            value = formState.quantity,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { formState = formState.copy(quantity = it) }
        )
        FormTextField(
            label = "Price $$$",
            value = formState.price,
            onValueChange = { formState = formState.copy(price = it) }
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