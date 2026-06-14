package com.jj.maymay.view.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.jj.maymay.view.components.DetailRow
import com.jj.maymay.view.navigation.Routes
import com.jj.maymay.viewModel.TransactionViewModel

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmTransactionScreen(
    viewModel: TransactionViewModel,
    navController: NavController
) {
    val header by viewModel.activeHeader.collectAsStateWithLifecycle()
    val items by viewModel.activeItems.collectAsStateWithLifecycle()
    val total by viewModel.transactionTotal.collectAsStateWithLifecycle()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Transaction Details") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            LazyColumn(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
                item {
                    Text(
                        text = header?.transactionName ?: "No name assigned",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    DetailRow(
                        label = "Place",
                        value = header?.placeName ?: "No place assigned"
                    )
                    DetailRow(
                        label = "Date",
                        value = header?.formattedDate ?: System.currentTimeMillis().toString()
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Items",
                        style = MaterialTheme.typography.titleMedium
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                }

                items(items) { item ->
                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                            DetailRow(
                                label = "Article",
                                value = item.itemName
                            )
                            DetailRow(
                                label = "Quantity",
                                value = "${item.quantity} ${item.unitType}"
                            )
                            DetailRow(
                                label = "Price",
                                value = "$${item.pricePerUnit}"
                            )
                            DetailRow(
                                label = "Subtotal",
                                value = "$${String.format("%.2f", item.quantity * item.pricePerUnit)}"
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        }
                    }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    DetailRow(
                        label = "Total",
                        value = "$${String.format("%.2f", total)}"
                    )
                }
            }
            Button(
                onClick = {
                viewModel.commitFullTransactionToDb {
                    navController.navigate(Routes.HISTORY_SCREEN) {
                        popUpTo(Routes.HISTORY_SCREEN) { inclusive = true }
                    }
                }
            },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Confirm & Save")
            }
        }
    }
}

