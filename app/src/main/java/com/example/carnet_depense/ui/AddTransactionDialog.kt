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

    }
}