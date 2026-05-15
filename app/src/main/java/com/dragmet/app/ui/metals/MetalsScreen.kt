package com.dragmet.app.ui.metals

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dragmet.app.api.Metal
import com.dragmet.app.api.ApiClient
import kotlinx.coroutines.launch
import kotlin.math.floor

@Composable
fun MetalsScreen() {
    val scope = rememberCoroutineScope()
    var metals by remember { mutableStateOf<List<Metal>>(emptyList()) }
    var usdRate by remember { mutableStateOf(0.0) }
    var isLoading by remember { mutableStateOf(false) }

    // Загрузка данных при входе на экран
    LaunchedEffect(Unit) {
        isLoading = true
        try {
            val response = ApiClient.apiService.getAllData("getAll")
            metals = response.metals.metals
            usdRate = response.metals.usdRate
        } catch (e: Exception) { e.printStackTrace() }
        isLoading = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            item {
                UsdRateCard(usdRate)
                Spacer(Modifier.height(12.dp))
            }
            items(metals) { metal ->
                MetalRow(metal)
            }
        }
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}

@Composable
fun UsdRateCard(rate: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF4CCCC)),
        border = BorderStroke(1.dp, Color.Black),
        shape = RoundedCornerShape(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Курс доллара", style = MaterialTheme.typography.labelMedium)
            Text("1 USD = ${String.format("%.2f", rate)} руб.", fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)
        }
    }
}

@Composable
fun MetalRow(metal: Metal) {
    val backgroundColor = when (metal.name.lowercase()) {
        "золото", "gold" -> Color(0xFFFFD966)
        "платина", "platinum" -> Color(0xFFCFE2F3)
        "палладий", "palladium" -> Color(0xFFA4C2F4)
        "серебро", "silver" -> Color(0xFFD9D9D9)
        "родий", "rhodium" -> Color(0xFF93C47D)
        else -> Color.White
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RectangleShape,
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(metal.name, fontWeight = FontWeight.Bold)
            Text("${floor(metal.rubPerGram).toInt()} ₽", fontWeight = FontWeight.Bold)
        }
    }
}
