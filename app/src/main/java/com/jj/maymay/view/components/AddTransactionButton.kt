package com.jj.maymay.view.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.jj.maymay.view.screens.NewTransactionScreen
import com.jj.maymay.viewModel.TransactionViewModel

@Composable
fun AddTransactionButton(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Icon(Icons.Filled.Add, contentDescription = "New Transaction")
    }
}