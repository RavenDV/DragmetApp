package com.dragmet.app.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    // Убрали /exec с конца и добавили закрывающий слэш /
    private const val BASE_URL = "https://script.google.com"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Назвали переменную apiService, чтобы ViewModel её увидела
    val apiService: ApiService = retrofit.create(ApiService::class.java)
}
