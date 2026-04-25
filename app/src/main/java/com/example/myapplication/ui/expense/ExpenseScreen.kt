package com.example.myapplication.ui.expense

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.ExpenseViewModel

@Composable
fun ExpenseScreen(viewModel: ExpenseViewModel) {
    val expenses by viewModel.expenses.collectAsState()
    val total by viewModel.totalAmount.collectAsState()
    val dialogId by viewModel.showDialogFor.collectAsState()

    var nameInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }

    // Перевірка валідності кнопки
    val isButtonEnabled = nameInput.isNotBlank() &&
            (amountInput.toDoubleOrNull() ?: 0.0) > 0

    // Основний контейнер з сірим фоном
    Scaffold(
        containerColor = androidx.compose.ui.graphics.Color(0xFFF5F6F8))
    { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 20.dp))
        {
            // Заголовок
            Spacer(modifier = Modifier.height(24.dp))
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text(
                    text = "Витрати за день",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold)
            }

            Row(
                modifier = Modifier.padding(top = 4.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically)
            {
            Text(
                text = "Разом: ",
                style = MaterialTheme.typography.titleLarge,
                color = androidx.compose.ui.graphics.Color.Gray) // Сірий для підпису
            Text(
                text = "₴${"%.2f".format(total)}",
                style = MaterialTheme.typography.titleLarge,
                color = androidx.compose.ui.graphics.Color(0xFFFF3B30), // Червоний для цифр
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Поля введення
            TextField(
                value = nameInput,
                onValueChange = { nameInput = it },
                placeholder = { Text("Назва (напр. Кава)") },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                    unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent))

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = amountInput,
                onValueChange = { amountInput = it },
                placeholder = { Text("Сума") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                    unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent))

            // Блакитна кнопка
            Button(
                onClick = {
                    viewModel.addExpense(nameInput, amountInput.toDouble())
                    nameInput = ""; amountInput = ""
                },
                enabled = isButtonEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(56.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = androidx.compose.ui.graphics.Color(0xFF45818e),
                    disabledContainerColor = androidx.compose.ui.graphics.Color(0xFFa2c4c9))
            ) {
                Text("+ Додати витрату", style = MaterialTheme.typography.titleMedium)
            }

            // Список
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(expenses, key = { it.id }) { expense ->
                    ExpenseCard(expense) { viewModel.onRemoveRequest(expense.id) }
                }
            }

            // Підказка внизу
            Text(
                text = "довгий тап —> видалити",
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = androidx.compose.ui.graphics.Color.Gray)
        }
    }

    // Діалог підтвердження
    if (dialogId != null) {
        AlertDialog(
            onDismissRequest = { viewModel.onRemoveRequest(null) },
            title = { Text("Видалити витрату?") },
            text = { Text("Ви впевнені, що хочете видалити цей запис?") },
            confirmButton = {
                TextButton(onClick = { viewModel.confirmDeletion() }) { Text("Так") }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.onRemoveRequest(null) }) { Text("Скасувати") }
            }
        )
    }
}