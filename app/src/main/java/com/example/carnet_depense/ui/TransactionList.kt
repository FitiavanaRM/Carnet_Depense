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
fun TransactionItem(
    transaction: TransactionEntity,
    modifier: Modifier = Modifier
) {
    val isIncome = transaction.type == TransactionType.INCOME
    val amountColor = if (isIncome) {
        AppColors.Income
    } else {
        AppColors.Expense
    }

    val icon = if (isIncome) {
        Icons.Filled.SouthWest
    } else {
        Icons.Filled.NorthEast
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icône de la transaction
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(AppColors.CardGrey),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = if (isIncome) "Entrée" else "Dépense",
                tint = AppColors.Ink,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(Modifier.width(14.dp))

        // Libellé et date
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaction.label,
                color = AppColors.Ink,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = formatTransactionDate(transaction.createdAt),
                color = AppColors.Muted,
                fontSize = 14.sp
            )
        }

        Spacer(Modifier.width(12.dp))

        // Montant avec son signe
        Text(
            text = formatSignedAmount(
                transaction.amount,
                transaction.type
            ),
            color = amountColor,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
private fun EmptyTransactions(modifier: Modifier = Modifier) {

}
