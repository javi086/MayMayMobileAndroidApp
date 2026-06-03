package com.jj.maymay.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jj.maymay.viewModel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTransactionScreen(
    viewModel: TransactionViewModel,
    navController: NavController,
    transactionId: Long
) {
    val transaction by viewModel.getTransactionsById(transactionId).collectAsState(initial = null)
    val itemsState by viewModel.getItemsForTransactionById(transactionId).collectAsState(initial = null)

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
        val currentTransaction = transaction
        val currentItems = itemsState

        if (currentTransaction != null && currentItems != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {
                item {
                    Text(
                        text = currentTransaction.transactionName,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    DetailRow(
                        label = "Place",
                        value = currentTransaction.placeName
                    )
                    DetailRow(
                        label = "Date",
                        value = currentTransaction.formattedDate
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Items",
                        style = MaterialTheme.typography.titleMedium
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                }

                items(currentItems) { item ->
                    if (item != null) {
                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                            DetailRow(
                                label = "Article",
                                value = item.itemName
                            )
                            DetailRow(
                                label = "Category",
                                value = item.category
                            )
                            DetailRow(
                                label = "Quantity",
                                value = "${item.quantity} ${item.unitType}"
                            )
                            DetailRow(
                                label = "Price",
                                value = "$${item.pricePerUnit}"
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    DetailRow(
                        label = "Total",
                        value = "$${currentTransaction.total}"
                    )
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}
