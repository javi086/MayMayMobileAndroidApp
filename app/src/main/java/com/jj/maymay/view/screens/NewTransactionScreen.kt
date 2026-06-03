package com.jj.maymay.view.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState

import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController

import com.jj.maymay.model.TransactionHeader
import com.jj.maymay.view.components.FormTextField
import com.jj.maymay.view.navigation.Routes
import com.jj.maymay.viewModel.TransactionViewModel

@SuppressLint("SuspiciousIndentation")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewTransactionScreen(
    viewModel: TransactionViewModel,
    navController: NavController,
    sheetState: SheetState,
    onDismiss: () -> Unit
) {
    var headerState by remember { mutableStateOf(TransactionHeader()) }
    val scope = rememberCoroutineScope()


    ModalBottomSheet(
        onDismissRequest = { onDismiss() },
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .imePadding() //Calculate space for keyboard
        ) {
            FormTextField(
                label = "Transaction Name",
                value = headerState.transactionName,
                onValueChange = { headerState = headerState.copy(transactionName = it) }
            )
            FormTextField(
                label = "Place Name",
                value = headerState.placeName,
                onValueChange = { headerState = headerState.copy(placeName = it) }
            )


            Button(onClick = {
                scope.launch {
                    val newTransaction = TransactionHeader(
                        transactionName = headerState.transactionName,
                        placeName = headerState.placeName,
                        total = headerState.total,
                        date = System.currentTimeMillis(),
                    )

                    val transactionId = viewModel.addTransaction(newTransaction)
                    onDismiss()
                    navController.navigate(Routes.ADD_ITEM_SCREEN + "/$transactionId")
                }
            }) {
                Text("Save")
            }
        }
    }
}

