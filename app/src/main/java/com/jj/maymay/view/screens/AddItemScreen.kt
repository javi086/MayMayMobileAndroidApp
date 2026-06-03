package com.jj.maymay.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.jj.maymay.model.TransactionItem
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.viewModel.TransactionViewModel
import com.jj.maymay.model.Category
import com.jj.maymay.view.components.CategoryDropdown

@OptIn(ExperimentalMaterial3Api::class)
@Composable 
fun AddItemScreen(
    transactionId: Long,
    viewModel: TransactionViewModel,
    navController: NavHostController
) {
    var itemState by remember { mutableStateOf(TransactionItem()) }
    
    // We use local string states for numbers to avoid issues with decimal points while typing
    var quantityText by remember { mutableStateOf(itemState.quantity.toString()) }
    var priceText by remember { mutableStateOf(itemState.pricePerUnit.toString()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        FormTextField(
            label = "Article Name",
            value = itemState.itemName,
            onValueChange = { itemState = itemState.copy(itemName = it) }
        )
        // Category Dropdown
        val selectedCategory = try { 
            Category.valueOf(itemState.category) 
        } catch (e: Exception) { 
            Category.OTHER 
        }
        
        CategoryDropdown(
            selectedCategory = selectedCategory,
            onCategorySelected = { itemState = itemState.copy(category = it.name) },
            modifier = Modifier.fillMaxWidth()
        )
        FormTextField(
            label = "Unit type",
            value = itemState.unitType,
            onValueChange = { itemState = itemState.copy(unitType = it) }
        )
        FormTextField(
            label = "Quantity",
            value = quantityText,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { newValue ->
                quantityText = newValue
                val doubleValue = newValue.toDoubleOrNull() ?: 0.0
                itemState = itemState.copy(quantity = doubleValue)
            }
        )
        FormTextField(
            label = "Price $$$",
            value = priceText,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { newValue ->
                priceText = newValue
                val doubleValue = newValue.toDoubleOrNull() ?: 0.0
                itemState = itemState.copy(pricePerUnit = doubleValue)
            }
        )
    }
}

// A helper composable to keep our code clean and DRY
@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.outline)
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
    }
}

