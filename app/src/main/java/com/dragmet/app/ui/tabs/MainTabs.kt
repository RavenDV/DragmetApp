package com.dragmet.app.ui.tabs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dragmet.app.ui.cars.CarsListScreen
import com.dragmet.app.ui.metals.MetalsScreen
import com.dragmet.app.ui.probe.ProbeCalculatorScreen

@Composable
fun MainTabs() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf(
        Triple("Курс", Icons.AutoMirrored.Filled.TrendingUp, 0),
        Triple("Каталики", Icons.Default.DirectionsCar, 1),
        Triple("ПТП", Icons.Default.Inventory, 2),
        Triple("Проба", Icons.Default.Calculate, 3)
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { (title, icon, index) ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        label = { Text(title) },
                        icon = { Icon(icon, contentDescription = title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selected) {
                0 -> MetalsScreen()
                1 -> CarsListScreen()
                2 -> Text("ПТП — данные в разработке", modifier = Modifier.padding(16.dp))
                3 -> ProbeCalculatorScreen()
            }
        }
    }
}
