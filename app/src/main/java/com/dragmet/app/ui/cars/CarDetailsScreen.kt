package com.dragmet.app.ui.cars

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dragmet.app.api.Car

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDetailsScreen(car: Car, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали автомобиля") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Заголовок: Марка Модель Год
            Text(
                text = "${car.brand} ${car.model} ${car.year}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${car.body} | ${car.engine}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(Modifier.height(24.dp))

            // Блок с двумя катализаторами (как на макете)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Данные Pt/Pd/Rh пока фиксированные, так как их нет в текущем JSON
                CatalystDetailColumn(
                    title = "Катализатор 1",
                    pt = "0.000%", pd = "0.200%", rh = "0.014%",
                    weight = "0.6 кг", price = "8400 ₽"
                )

                CatalystDetailColumn(
                    title = "Катализатор 2",
                    pt = "0.110%", pd = "0.000%", rh = "0.003%",
                    weight = "0.8 кг", price = "3600 ₽"
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 24.dp))

            // Итоговая цена
            Text(
                text = "Итого: ${car.total}",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "Данные актуальны на текущий курс",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun CatalystDetailColumn(
    title: String,
    pt: String,
    pd: String,
    rh: String,
    weight: String,
    price: String
) {
    Column {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("Pt: $pt", style = MaterialTheme.typography.bodySmall)
        Text("Pd: $pd", style = MaterialTheme.typography.bodySmall)
        Text("Rh: $rh", style = MaterialTheme.typography.bodySmall)
        Text("Вес: $weight", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(4.dp))
        Text(price, style = MaterialTheme.typography.titleMedium, color = Color(0xFF388E3C))
    }
}
