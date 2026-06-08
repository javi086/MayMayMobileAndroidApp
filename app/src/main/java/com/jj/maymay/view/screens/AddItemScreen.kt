package com.jj.maymay.view.screens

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.jj.maymay.model.BusinessBudget
import com.jj.maymay.model.TransactionItem
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.viewModel.TransactionViewModel
import com.jj.maymay.model.Category
import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.model.UnitType
import com.jj.maymay.view.components.CategoryDropdown
import com.jj.maymay.view.components.ItemsFormatList
import com.jj.maymay.view.components.UnitTypeDropdown
import com.jj.maymay.view.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable 
fun AddItemScreen(
    viewModel: TransactionViewModel,
    navController: NavHostController
) {
    var itemState by remember { mutableStateOf(TransactionItem()) }
    val activeItemList = viewModel.activeItems
    //TODO MVP completed, work on this screen, I need to add the edit and remove logic and the the viewModel Exposed as a read-only StateFlow to the UI layer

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

        itemState = itemState.copy(subtotal = itemState.quantity * itemState.pricePerUnit)

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
            Button( onClick = {
                if(viewModel.activeItems.isEmpty()){
                    navController.navigate(Routes.HOME_SCREEN)
                } else {
                    navController.popBackStack()
                }
            }) {
                Text(text = "Cancel")
            }
            Button(onClick = {
                // 1. Add the current state to the ViewModel
                viewModel.addItem(itemState)
                // Clear local state for a fresh item
                itemState = TransactionItem()
                quantityText = "0.0"
                priceText = "0.0"
                println("Current list size: ${viewModel.activeItems.size}")
            }) {
                Text("Add more")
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
                    onDismissRequest = {}
                )
                }
            }
        }
}

// A helper composable to keep our code clean and DRY


