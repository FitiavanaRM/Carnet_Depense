package com.example.carnet_depense.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carnet_depense.data.TransactionType
import com.example.carnet_depense.viewmodel.FormState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionDialog(
    form: FormState,
    onTypeChange: (TransactionType) -> Unit,
    onAmountChange: (String) -> Unit,
    onLabelChange: (String) -> Unit,
    onCancel: () -> Unit,
    onSave: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onCancel,
        sheetState = sheetState,
        containerColor = AppColors.Background,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp)
        ) {
            Text(
                text = "Nouvelle transaction",
                color = AppColors.Ink,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))
            FieldLabel("Type")
            TypeSelector(selected = form.type, onSelect = onTypeChange)

            Spacer(Modifier.height(18.dp))
            FieldLabel("Montant")
            OutlinedTextField(
                value = form.amountInput,
                onValueChange = onAmountChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = fieldColors(),
                textStyle = androidx.compose.ui.text.TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                visualTransformation = ThousandsTransformation(),
                suffix = { Text("Ar", color = AppColors.Muted, fontSize = 18.sp) },
                isError = form.amountError != null,
                supportingText = form.amountError?.let { message -> { Text(message) } }
            )

            Spacer(Modifier.height(10.dp))
            FieldLabel("Libellé")
            OutlinedTextField(
                value = form.label,
                onValueChange = onLabelChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = fieldColors(),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { if (form.canSave) onSave() }),
                isError = form.labelError != null,
                supportingText = form.labelError?.let { message -> { Text(message) } }
            )

            Spacer(Modifier.height(6.dp))
            Text(
                text = "La date et l'heure sont enregistrées automatiquement.",
                color = AppColors.Muted,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, AppColors.Divider),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AppColors.Ink)
                ) {
                    Text("Annuler", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                Button(
                    onClick = onSave,
                    enabled = form.canSave,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.Ink,
                        contentColor = Color.White,
                        disabledContainerColor = AppColors.Divider,
                        disabledContentColor = AppColors.Muted
                    )
                ) {
                    Text("Enregistrer", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        color = AppColors.Muted,
        fontSize = 15.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = AppColors.Ink,
    unfocusedTextColor = AppColors.Ink,
    focusedBorderColor = AppColors.Ink,
    unfocusedBorderColor = AppColors.Divider,
    cursorColor = AppColors.Ink,
    focusedContainerColor = AppColors.Background,
    unfocusedContainerColor = AppColors.Background
)

// entree ou depense
@Composable
private fun TypeSelector(
    selected: TransactionType,
    onSelect: (TransactionType) -> Unit
) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(shape)
            .border(1.dp, AppColors.Divider, shape)
    ) {
        TypeOption(
            text = "Entrée",
            isSelected = selected == TransactionType.INCOME,
            onClick = { onSelect(TransactionType.INCOME) }
        )
        TypeOption(
            text = "Dépense",
            isSelected = selected == TransactionType.EXPENSE,
            onClick = { onSelect(TransactionType.EXPENSE) }
        )
    }
}

@Composable
private fun RowScope.TypeOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .background(if (isSelected) AppColors.Ink else AppColors.Background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (isSelected) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
            }
            Text(
                text = text,
                color = if (isSelected) Color.White else AppColors.Muted,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ajout espace a chaque 3 chiffre
private class ThousandsTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text
        val n = digits.length

        // Nombre d'espaces insérés avant la position i du texte d'origine
        fun separatorsUpTo(i: Int): Int {
            var count = 0
            for (j in 1..minOf(i, n - 1)) {
                if ((n - j) % 3 == 0) count++
            }
            return count
        }

        val mapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                offset + separatorsUpTo(offset)

            override fun transformedToOriginal(offset: Int): Int {
                var best = 0
                for (i in 0..n) {
                    if (i + separatorsUpTo(i) <= offset) best = i
                }
                return best
            }
        }

        return TransformedText(AnnotatedString(groupDigits(digits)), mapping)
    }
}