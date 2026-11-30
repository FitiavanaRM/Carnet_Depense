package com.example.carnet_depense.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carnet_depense.data.TransactionType
import com.example.carnet_depense.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val repository: TransactionRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    // tableau de bord
    val dashboardState: StateFlow<DashboardState> = combine(
        repository.totalIncome,
        repository.totalExpense,
        repository.latestTransactions
    ) { income, expense, transactions ->
        DashboardState(
            balance = income - expense,
            totalIncome = income,
            totalExpense = expense,
            transactions = transactions,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardState()
    )

    private val isFormOpen = savedStateHandle.getStateFlow(KEY_OPEN, false)
    private val typeName = savedStateHandle.getStateFlow(KEY_TYPE, TransactionType.EXPENSE.name)
    private val amountInput = savedStateHandle.getStateFlow(KEY_AMOUNT, "")
    private val label = savedStateHandle.getStateFlow(KEY_LABEL, "")
    private val isSaving = MutableStateFlow(false)

    val formState: StateFlow<FormState> = combine(
        isFormOpen,
        typeName,
        amountInput,
        label,
        isSaving
    ) { open, type, amount, text, saving ->
        FormState(
            isOpen = open,
            type = TransactionType.valueOf(type),
            amountInput = amount,
            label = text,
            isSaving = saving
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = FormState()
    )

    // Message d'erreur
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun openForm() {
        savedStateHandle[KEY_OPEN] = true
    }

    fun closeForm() {
        savedStateHandle[KEY_OPEN] = false
        savedStateHandle[KEY_TYPE] = TransactionType.EXPENSE.name
        savedStateHandle[KEY_AMOUNT] = ""
        savedStateHandle[KEY_LABEL] = ""
    }

    fun onTypeChange(type: TransactionType) {
        savedStateHandle[KEY_TYPE] = type.name
    }

    fun onAmountChange(raw: String) {
        // On garde uniquement les chiffres
        val digits = raw.filter { it.isDigit() }.take(MAX_AMOUNT_DIGITS)
        // On enlève les zéros inutiles au début
        val cleaned = digits.trimStart('0').ifEmpty { if (digits.isNotEmpty()) "0" else "" }
        savedStateHandle[KEY_AMOUNT] = cleaned
    }

    fun onLabelChange(text: String) {
        savedStateHandle[KEY_LABEL] = text.take(MAX_LABEL_LENGTH)
    }

    fun saveTransaction() {
        val form = formState.value
        // on enregistre pas l'invalide
        if (!form.canSave) return

        viewModelScope.launch {
            isSaving.value = true
            try {
                repository.addTransaction(
                    type = form.type,
                    amount = form.amount,
                    label = form.label
                )
                closeForm()
            } catch (e: Exception) {
                _errorMessage.value = "Impossible d'enregistrer la transaction, Réessayez!"
            } finally {
                isSaving.value = false
            }
        }
    }

    fun onErrorShown() {
        _errorMessage.value = null
    }

    private companion object {
        const val KEY_OPEN = "form_open"
        const val KEY_TYPE = "form_type"
        const val KEY_AMOUNT = "form_amount"
        const val KEY_LABEL = "form_label"
        const val MAX_AMOUNT_DIGITS = 12
        const val MAX_LABEL_LENGTH = 60
    }
}