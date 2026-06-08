package com.jj.maymay.view.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.jj.maymay.viewModel.TransactionViewModel
@SuppressLint("SuspiciousIndentation", "DefaultLocale")
@Composable
fun HistoryScreen(
    viewModel: TransactionViewModel,
    navController: NavController
) {
    val transactionList by viewModel.transactions.collectAsStateWithLifecycle(initialValue = emptyList())

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            if (transactionList.isNotEmpty()) {
                LazyColumn() {
                    items(transactionList) { transaction ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            onClick = { /**/ }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = transaction.transactionName,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                    Text(
                                        text = "$${String.format("%.2f", transaction.total)}",
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                    Text(
                                        text = transaction.formattedDate,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "There is no transactions yet.")
                    Text(text = "Please select '+' to add a new transaction.")
                }
            }


        }
}