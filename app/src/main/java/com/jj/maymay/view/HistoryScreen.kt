package com.jj.maymay.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jj.maymay.viewModel.TransactionViewModel
@Composable
fun HistoryScreen(viewModel: TransactionViewModel) {
    val transactionList by viewModel.transactions.collectAsStateWithLifecycle(initialValue = emptyList())

    LazyColumn {
        items(transactionList) { transaction ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = transaction.formattedDate, style = MaterialTheme.typography.labelSmall)
                        Text(text = transaction.placeName, style = MaterialTheme.typography.labelSmall)
                    }
                    Text(text = transaction.articleName, style = MaterialTheme.typography.titleLarge)
                    Text(text = "$${transaction.subtotal}", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}