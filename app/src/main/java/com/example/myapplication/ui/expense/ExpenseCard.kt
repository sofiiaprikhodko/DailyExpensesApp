package com.example.myapplication.ui.expense

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Expense

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ExpenseCard(expense: Expense, onLongClick: () -> Unit) {
    // Підбір іконки за ключовими словами
    val icon = when {
        expense.name.contains("Продукти", ignoreCase = true) -> "🛒"
        expense.name.contains("Проїзд", ignoreCase = true) -> "🚌"
        expense.name.contains("Кава", ignoreCase = true) -> "☕"
        else -> "💰"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .combinedClickable(
                onClick = { },
                onLongClick = onLongClick),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp), // Округлі кути
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp))
    {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically)
        {
            // Кружечок з іконкою
            Surface(
                modifier = Modifier.size(50.dp),
                shape = androidx.compose.foundation.shape.CircleShape,
                color = androidx.compose.ui.graphics.Color(0xFFFFEBEE)) // Рожевий фон
            {
                Box(contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text(text = icon, style = MaterialTheme.typography.headlineSmall)
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = expense.name,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f))

            Text(
                text = "₴${"%.2f".format(expense.amount)}",
                style = MaterialTheme.typography.titleLarge,
                color = androidx.compose.ui.graphics.Color(0xFFE53935), // Червоний
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        }
    }
}