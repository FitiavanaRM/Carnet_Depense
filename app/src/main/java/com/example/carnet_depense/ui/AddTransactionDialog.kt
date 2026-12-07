package com.example.carnet_depense.ui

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

        OutlinedTextField(
            value = form.amountInput,
            onValueChange = onAmountChange,
            // ...
        )

        OutlinedTextField(
            value = form.label,
            onValueChange = onLabelChange,
            // ...
        )
    }
}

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
