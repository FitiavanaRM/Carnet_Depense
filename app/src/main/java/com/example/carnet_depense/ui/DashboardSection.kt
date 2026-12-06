package com.example.carnet_depense.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NorthEast
import androidx.compose.material.icons.filled.SouthWest
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carnet_depense.viewmodel.DashboardState

@Composable
fun DashboardSection(
    state: DashboardState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BalanceCard(balance = state.balance)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SummaryCard(
                title = "Entrées",
                amount = state.totalIncome,
                color = AppColors.Income,
                icon = Icons.Filled.SouthWest,
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "Dépenses",
                amount = state.totalExpense,
                color = AppColors.Expense,
                icon = Icons.Filled.NorthEast,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun BalanceCard(balance: Long) {
    // Vert si le solde est positif ou nul, rouge s'il est négatif
    val balanceColor = if (balance >= 0) AppColors.IncomeOnDark else AppColors.ExpenseOnDark

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.Ink)
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp)) {
            Text(
                text = "Solde",
                color = AppColors.OnDarkMuted,
                fontSize = 16.sp
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = formatAr(balance),
                color = balanceColor,
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Entrées − dépenses",
                color = AppColors.OnDarkMuted,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
private fun SummaryCard(
    title: String,
    amount: Long,
    color: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.CardGrey)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
            Row {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = AppColors.Muted,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = title,
                    color = AppColors.Muted,
                    fontSize = 15.sp
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = formatAr(amount),
                color = color,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
        }
    }
}