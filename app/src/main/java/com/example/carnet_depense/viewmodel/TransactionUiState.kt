package com.example.carnet_depense.viewmodel

import com.example.carnet_depense.data.TransactionEntity
import com.example.carnet_depense.data.TransactionType

// donné affiché
data class DashboardState(
    val balance: Long = 0L,
    val totalIncome: Long = 0L,
    val totalExpense: Long = 0L,
    val transactions: List<TransactionEntity> = emptyList(),
    val isLoading: Boolean = true
)

// formulaire nouveau transaction
data class FormState(
    val isOpen: Boolean = false,
    val type: TransactionType = TransactionType.EXPENSE,
    val amountInput: String = "",
    val label: String = "",
    val isSaving: Boolean = false
) {
    // Montant
    val amount: Long
        get() = amountInput.toLongOrNull() ?: 0L

    // Message d'erreur
    val amountError: String?
        get() = if (amountInput.isNotEmpty() && amount <= 0L) {
            "Le montant doit être supérieur à zéro"
        } else null

    val labelError: String?
        get() = if (label.isNotEmpty() && label.isBlank()) {
            "Le libellé ne doit pas être vide"
        } else null

    // validation
    val isValid: Boolean
        get() = amount > 0L && label.isNotBlank()

    // Le bouton Enregistrer est actif uniquement si c'est valide
    val canSave: Boolean
        get() = isValid && !isSaving
}