package com.example.mindmoney.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallets")
data class Wallet(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val balance: Double,
    val currency: String = "IDR", // Default Rupiah, bisa dipilih
    val icon: String = "wallet"
)

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val walletId: Long,
    val targetWalletId: Long? = null, // Untuk transfer antar dompet
    val type: String, // "INCOME" (Pemasukan), "EXPENSE" (Pengeluaran), "TRANSFER" (Transfer)
    val amount: Double,
    val category: String,
    val note: String,
    val date: Long // Format tanggal dalam bentuk angka (Timestamp)
)
