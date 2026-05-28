package com.jj.maymay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.jj.maymay.data.AppDatabase
import com.jj.maymay.data.TransactionViewModelFactory
import com.jj.maymay.ui.theme.MayMayTheme
import com.jj.maymay.view.InputScreen
import com.jj.maymay.viewModel.TransactionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val factory = TransactionViewModelFactory(database.appDao())
        val viewModel = ViewModelProvider(this, factory)[TransactionViewModel::class.java]
        
        enableEdgeToEdge()
        setContent {
            MayMayTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        InputScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}
