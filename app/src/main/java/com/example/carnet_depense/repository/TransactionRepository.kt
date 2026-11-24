package com.example.carnet_depense.repository

import com.example.carnet_depense.data.TransactionDao
import com.example.carnet_depense.data.TransactionEntity
import com.example.carnet_depense.data.TransactionType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val dao: TransactionDao
){
    // recent transac
    val latestTransactions: Flow<List<TransactionEntity>> = dao.observeLatest()

    // Somme entree
    val totalIncome: Flow<Long> = dao.observeTotalIncome()

    // somme n depense
    val totalExpense: Flow<Long> = dao.observeTotalExpense()

    // enregistre nv transaction
    suspend fun addTransaction(type: TransactionType, amount: Long, label: String) {
        dao.insert(
            TransactionEntity(
                type = type,
                amount = amount,
                label = label.trim(),
                createdAt = System.currentTimeMillis()
            )
        )
    }
}