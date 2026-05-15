package com.dragmet.app.api

import com.google.gson.annotations.SerializedName

// Главный ответ от getAll
data class AllDataResponse(
    val metals: MetalsWrapper,
    val cars: List<Car>
)

data class MetalsWrapper(
    val metals: List<Metal>,
    val usdRate: Double
)

data class Metal(
    val name: String,
    val usdPerOunce: Double,
    val rubPerGram: Double,
    val manualPrice: Any? // Используем Any?, так как в JSON может прийти число или пустая строка ""
)

data class Car(
    val brand: String,
    val model: String,
    val year: String,
    val body: String,
    val engine: String,
    val total: String
)
