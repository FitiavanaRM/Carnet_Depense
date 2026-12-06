package com.example.carnet_depense.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.carnet_depense.data.TransactionEntity

@Composable
fun TransactionList(
    transactions: List<TransactionEntity>,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    when {
        // Pendant le chargement, on n'affiche rien
        isLoading -> Unit

        // Aucune transaction enregistrée
        transactions.isEmpty() -> EmptyTransactions(modifier = modifier)

        // Affichage de la liste des transactions
        else -> LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            items(
                items = transactions,
                key = { it.id }
            ) { transaction ->
                TransactionItem(transaction = transaction)
            }
        }
    }
}

@Composable
fun TransactionItem(transaction: TransactionEntity) {

}

@Composable
private fun EmptyTransactions(modifier: Modifier = Modifier) {

}
