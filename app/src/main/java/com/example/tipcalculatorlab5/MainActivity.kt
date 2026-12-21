package com.example.tipcalculatorlab5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TipCalculatorScreen()
        }
    }
}

@Composable
fun TipCalculatorScreen() {
    var orderSum by remember { mutableStateOf("") }
    var dishesCount by remember { mutableStateOf("") }
    var tipPercent by remember { mutableStateOf(0f) }

    val count = dishesCount.toIntOrNull() ?: 0

    // Программный выбор скидки по количеству блюд
    val selectedDiscount = when {
        count in 1..2 -> 3
        count in 3..5 -> 5
        count in 6..10 -> 7
        count > 10 -> 10
        else -> 0
    }

    // Расчёт
    val sum = orderSum.toDoubleOrNull() ?: 0.0
    val sumWithDiscount = sum * (1 - selectedDiscount / 100.0)
    val tipAmount = sumWithDiscount * (tipPercent / 100.0)
    val total = sumWithDiscount + tipAmount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0E0E0))
            .padding(24.dp)
    ) {
        // Сумма заказа
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Сумма заказа: ", fontSize = 14.sp, color = Color.Black)
            BasicTextField(
                value = orderSum,
                onValueChange = { orderSum = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                textStyle = TextStyle(color = Color.Black, fontSize = 14.sp),
                modifier = Modifier
                    .width(160.dp)
                    .background(Color(0xFFFFC0CB))
                    .padding(6.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Количество блюд
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Количество блюд: ", fontSize = 14.sp, color = Color.Black)
            BasicTextField(
                value = dishesCount,
                onValueChange = { dishesCount = it.filter { ch -> ch.isDigit() } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = TextStyle(color = Color.Black, fontSize = 14.sp),
                modifier = Modifier
                    .width(70.dp)
                    .background(Color(0xFFFFC0CB))
                    .padding(6.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Чаевые
        Text(text = "Чаевые: ${tipPercent.toInt()}%", fontSize = 12.sp, color = Color.Black)
        Slider(
            value = tipPercent,
            valueRange = 0f..25f,
            onValueChange = { tipPercent = it },
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "0", fontSize = 18.sp, color = Color.Black)
            Text(text = "25", fontSize = 18.sp, color = Color.Black)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Скидка и радиокнопки
        Row(verticalAlignment = Alignment.Top) {
            Text(text = "Скидка:", fontSize = 22.sp, color = Color.Black)
            Spacer(modifier = Modifier.width(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                RadioItem("3%", selectedDiscount == 3)
                RadioItem("5%", selectedDiscount == 5)
                RadioItem("7%", selectedDiscount == 7)
                RadioItem("10%", selectedDiscount == 10)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // решил вывести, а то чето ваще странно
        Text(
            text = "Чаевые: ${"%.2f".format(tipAmount)}",
            fontSize = 16.sp,
            color = Color.Black
        )
        Text(
            text = "Итого: ${"%.2f".format(total)}",
            fontSize = 20.sp,
            color = Color.Black
        )
    }
}

@Composable
fun RadioItem(label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        RadioButton(selected = selected, onClick = null)
        Text(text = label, fontSize = 18.sp, color = Color.Black)
    }
}