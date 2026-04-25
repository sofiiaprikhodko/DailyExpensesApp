package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Expense
import kotlinx.coroutines.flow.*

class ExpenseViewModel : ViewModel() {
    // Основний стан списку
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses.asStateFlow()

    // Реактивна загальна сума (похідний стан)
    val totalAmount: StateFlow<Double> = _expenses
        .map { list -> list.sumOf { it.amount } }
        .stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    // Стан для AlertDialog (зберігає id елемента, який хочемо видалити)
    private val _showDialogFor = MutableStateFlow<Int?>(null)
    val showDialogFor: StateFlow<Int?> = _showDialogFor.asStateFlow()

    private var nextId = 0

    fun addExpense(name: String, amount: Double) {
        val newExpense = Expense(
            id = nextId++,
            name = name,
            amount = amount
        )
        _expenses.value += newExpense
    }

    fun onRemoveRequest(id: Int?) {
        _showDialogFor.value = id
    }

    fun confirmDeletion() {
        val idToDelete = _showDialogFor.value
        _expenses.value = _expenses.value.filter { it.id != idToDelete }
        _showDialogFor.value = null
    }
}