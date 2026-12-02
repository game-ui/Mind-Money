package com.example.mindmoney

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mindmoney.ui.MainViewModel
import com.example.mindmoney.ui.screens.HomeScreen
import com.example.mindmoney.ui.theme.MindMoneyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MindMoneyTheme {
                val viewModel: MainViewModel = viewModel()
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToAdd = {
                        // Nanti diarahkan ke halaman tambah transaksi
                    }
                )
            }
        }
    }
}
