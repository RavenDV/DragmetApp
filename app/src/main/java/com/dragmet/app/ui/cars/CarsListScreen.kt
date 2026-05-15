package com.dragmet.app.ui.cars

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dragmet.app.api.Car
import com.dragmet.app.api.ApiClient

@Composable
fun CarsListScreen() {
    var cars by remember { mutableStateOf<List<Car>>(emptyList()) }
    var brandFilter by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            val response = ApiClient.apiService.getAllData("getAll")
            cars = response.cars
        } catch (e: Exception) { e.printStackTrace() }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = brandFilter,
            onValueChange = { brandFilter = it },
            label = { Text("Поиск по марке") },
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )

        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            items(cars.filter { it.brand.contains(brandFilter, ignoreCase = true) }) { car ->
                CarCard(car)
            }
        }
    }
}

@Composable
fun CarCard(car: Car) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("${car.brand} ${car.model}", style = MaterialTheme.typography.titleMedium)
            Text(car.total, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}
