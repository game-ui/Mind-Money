package com.example.mindmoney.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mindmoney.data.AppDatabase
import com.example.mindmoney.data.Transaction
import com.example.mindmoney.data.Wallet
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val walletDao = database.walletDao()
    private val transactionDao = database.transactionDao()

    val wallets: StateFlow<List<Wallet>> = walletDao.getAllWallets()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val transactions: StateFlow<List<Transaction>> = transactionDao.getAllTransactions()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addWallet(name: String, balance: Double, currency: String) {
        viewModelScope.launch {
            walletDao.insertWallet(Wallet(name = name, balance = balance, currency = currency))
        }
    }

    fun addTransaction(walletId: Long, targetWalletId: Long?, type: String, amount: Double, category: String, note: String) {
        viewModelScope.launch {
            val transaction = Transaction(
                walletId = walletId,
                targetWalletId = targetWalletId,
                type = type,
                amount = amount,
                category = category,
                note = note,
                date = System.currentTimeMillis()
            )
            transactionDao.insertTransaction(transaction)

            // Logika pembaruan saldo dompet otomatis
            wallets.value.find { it.id == walletId }?.let { sourceWallet ->
                when (type) {
                    "EXPENSE" -> {
                        walletDao.updateWallet(sourceWallet.copy(balance = sourceWallet.balance - amount))
                    }
                    "INCOME" -> {
                        walletDao.updateWallet(sourceWallet.copy(balance = sourceWallet.balance + amount))
                    }
                    "TRANSFER" -> {
                        if (targetWalletId != null) {
                            val targetWallet = wallets.value.find { it.id == targetWalletId }
                            if (targetWallet != null) {
                                walletDao.updateWallet(sourceWallet.copy(balance = sourceWallet.balance - amount))
                                walletDao.updateWallet(targetWallet.copy(balance = targetWallet.balance + amount))
                            }
                        }
                    }
                }
            }
        }
    }
}
