package com.example.carnet_depense.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.NorthEast
import androidx.compose.material.icons.filled.SouthWest
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carnet_depense.data.TransactionEntity
import com.example.carnet_depense.data.TransactionType

@Composable
fun TransactionList(
    transactions: List<TransactionEntity>,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    when {
        // Pendant le chargement, on n'affiche rien
        isLoading -> Box(modifier = modifier)

        transactions.isEmpty() -> EmptyTransactions(modifier = modifier)

        else -> LazyColumn(
            modifier = modifier,
            // Espace en bas pour que le bouton flottant ne cache pas la dernière ligne
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            items(items = transactions, key = { it.id }) { transaction ->
                TransactionItem(transaction = transaction)
                HorizontalDivider(color = AppColors.Divider)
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
    val amountColor = if (isIncome) AppColors.Income else AppColors.Expense
    val icon = if (isIncome) Icons.Filled.SouthWest else Icons.Filled.NorthEast

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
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

        Text(
            text = formatSignedAmount(transaction.amount, transaction.type),
            color = amountColor,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
private fun EmptyTransactions(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(AppColors.CardGrey),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.CreditCard,
                contentDescription = null,
                tint = AppColors.Muted,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(Modifier.padding(top = 16.dp))
        Text(
            text = "Aucune transaction pour l'instant",
            color = AppColors.Ink,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.padding(top = 6.dp))
        Text(
            text = "Appuyez sur + pour noter votre première entrée ou dépense.",
            color = AppColors.Muted,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}