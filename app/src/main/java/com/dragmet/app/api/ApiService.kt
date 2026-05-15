package com.dragmet.app.api

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("exec")
    suspend fun getAllData(
        @Query("action") action: String = "getAll"
    ): AllDataResponse
}
