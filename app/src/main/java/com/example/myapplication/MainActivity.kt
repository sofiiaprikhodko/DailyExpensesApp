package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.expense.ExpenseScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.ExpenseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                // Отримуємо екземпляр ViewModel
                val expenseViewModel: ExpenseViewModel = viewModel()

                // Викликаємо головний екран
                ExpenseScreen(viewModel = expenseViewModel)
            }
        }
    }
}