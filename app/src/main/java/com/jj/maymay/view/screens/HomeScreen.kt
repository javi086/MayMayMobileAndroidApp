package com.jj.maymay.view.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jj.maymay.view.components.AddTransactionButton
import com.jj.maymay.view.components.MyTopAppBar
import com.jj.maymay.view.navigation.Routes
import com.jj.maymay.viewModel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TransactionViewModel,
    navController: NavController
) {

    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    Scaffold(
        topBar = {
            MyTopAppBar()
        },
        floatingActionButton = {
            AddTransactionButton(
                onClick = { showBottomSheet = true }
            )
         },

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "This screen is under construction")
        }
        if (showBottomSheet) {
            NewTransactionScreen(
                viewModel = viewModel,
                navController = navController,
                sheetState = sheetState,
                onDismiss = { showBottomSheet = false } // Pass callback to turn state off
            )
        }
    }
}