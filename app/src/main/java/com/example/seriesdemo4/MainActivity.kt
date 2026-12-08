
package com.example.seriesdemo4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SeriesApp()
            }
        }
    }
}

@Composable
fun SeriesApp() {
    var sum by remember { mutableDoubleStateOf(0.0) }
    var lastTerm by remember { mutableDoubleStateOf(0.0) }
    var count by remember { mutableIntStateOf(0) }
    var calculated by remember { mutableStateOf(false) }

    val epsilon = 0.001

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Вычисление суммы ряда",
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "S = 1 + 1/4 + 1/9 + 1/16 + ...",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Точность: $epsilon",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Условие остановки: |aₙ| < ε",
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                var n = 1
                var term = 1.0

                sum = 0.0
                lastTerm = 0.0
                count = 0

                while (abs(term) >= epsilon) {
                    sum += term
                    lastTerm = term
                    count++

                    n++
                    term = 1.0 / (n * n)
                }

                calculated = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Вычислить сумму")
        }
        OutlinedButton(
            onClick = {
                sum = 0.0
                lastTerm = 0.0
                count = 0
                calculated = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сбросить результаты")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (calculated) {
            Text(
                text = "Результат вычисления",
                fontSize = 21.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Сумма: ${String.format(Locale.US, "%.6f", sum)}",
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Последнее слагаемое: ${
                    String.format(Locale.US, "%.8f", lastTerm)
                }",
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Количество повторений: $count",
                fontSize = 16.sp
            )
        } else {
            Text(
                text = "Нажмите кнопку для вычисления",
                fontSize = 16.sp
            )
        }
    }
}
