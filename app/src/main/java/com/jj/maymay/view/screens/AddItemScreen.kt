package com.jj.maymay.view.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.jj.maymay.model.TransactionItem
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.viewModel.TransactionViewModel
import com.jj.maymay.model.Category
import com.jj.maymay.model.UnitType
import com.jj.maymay.view.components.CategoryDropdown
import com.jj.maymay.view.components.ItemsFormatList
import com.jj.maymay.view.components.UnitTypeDropdown
import com.jj.maymay.view.navigation.Routes

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable 
fun AddItemScreen(
    viewModel: TransactionViewModel,
    navController: NavHostController
) {
    var itemState by remember { mutableStateOf(TransactionItem()) }
    val activeItemList by viewModel.activeItems.collectAsStateWithLifecycle()
    var isEdited by remember { mutableStateOf(false) }

    //TODO WHY i AM GETTING DUPLICATED RECORS WHEN i SAVE A RECORD THAT HAS BEEN UPDATED, WHY THE SIZE OF THE LIST IS LESS ONE????

    // We use local string states for numbers to avoid issues with decimal points while typing
    var quantityText by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }

    // Initialize text fields when itemState changes (e.g., when editing)
    remember(itemState) {
        if (quantityText != itemState.quantity.toString() && !isEdited) {
             quantityText = if (itemState.quantity == 0.0) "" else itemState.quantity.toString()
        }
        if (priceText != itemState.pricePerUnit.toString() && !isEdited) {
             priceText = if (itemState.pricePerUnit == 0.0) "" else itemState.pricePerUnit.toString()
        }
        true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        FormTextField(
            label = "Article Name",
            value = itemState.itemName,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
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
        // Unit Type Dropdown
        val selectedUnit = try {
            UnitType.valueOf(itemState.unitType)
        } catch (e: Exception) {
            UnitType.OTHER
        }

        UnitTypeDropdown(
            selectedUnit = selectedUnit,
            onUnitSelected = { itemState = itemState.copy(unitType = it.name) },
            modifier = Modifier.fillMaxWidth()
        )
        FormTextField(
            label = "Quantity",
            value = quantityText,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { newValue ->
                if (newValue.isEmpty() || newValue.all { it.isDigit() || it == '.' }) {
                    if (newValue.count { it == '.' } <= 1) {
                        quantityText = newValue
                        val doubleValue = newValue.toDoubleOrNull() ?: 0.0
                        itemState = itemState.copy(quantity = doubleValue)
                    }
                }
            },
            modifier = Modifier.onFocusChanged { focusState ->
                if (focusState.isFocused && (quantityText == "0.0" || quantityText == "0")) {
                    quantityText = ""
                }
            }
        )
        FormTextField(
            label = "Price $$$",
            value = priceText,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { newValue ->
                if (newValue.isEmpty() || newValue.all { it.isDigit() || it == '.' }) {
                    if (newValue.count { it == '.' } <= 1) {
                        priceText = newValue
                        val doubleValue = newValue.toDoubleOrNull() ?: 0.0
                        itemState = itemState.copy(pricePerUnit = doubleValue)
                    }
                }
            },
            modifier = Modifier.onFocusChanged { focusState ->
                if (focusState.isFocused && (priceText == "0.0" || priceText == "0")) {
                    priceText = ""
                }
            }
        )

        itemState = itemState.copy(subtotal = itemState.quantity * itemState.pricePerUnit)

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
            Button( onClick = {
                if(activeItemList.isEmpty()){
                    navController.navigate(Routes.HOME_SCREEN)
                } else {
                    navController.popBackStack()
                }
            }) {
                Text(text = "Cancel")
            }
            Button(onClick = {
                if (isEdited) {
                    viewModel.updateItem(itemState)
                } else {
                    // 1. Add the current state to the ViewModel
                    viewModel.addItemToTheList(itemState)
                }
                // Clear local state for a fresh item
                itemState = TransactionItem()
                quantityText = ""
                priceText = ""
                isEdited = false
                println("Current list size: ${activeItemList.size}")
            }) {
                Text(text = if (isEdited) "Update " else "Add")
            }
            Button( onClick = {navController.navigate(Routes.CONFIRM_TRANSACTION_SCREEN)}) {
                Text(text = "Finish")
            }
        }

        Spacer(modifier = Modifier.padding(2.dp))

        HorizontalDivider( modifier = Modifier.padding(vertical = 8.dp),
            thickness = 1.dp,
            color = Color.Gray)

        Text(
            text = "Items in the list",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn() {
            items(activeItemList) { item ->
                ItemsFormatList(
                    itemName = item.itemName,
                    subTotal = "$${String.format("%.2f", item.subtotal)}",
                    onDelete = { viewModel.removeItemFromTheList(item) },
                    onEdit = {
                        isEdited = true
                        itemState = item
                        quantityText = item.quantity.toString()
                        priceText = item.pricePerUnit.toString()
                    }
                )
                }
            }
        }
}

// A helper composable to keep our code clean and DRY


