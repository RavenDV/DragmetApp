interface ApiService {
    @GET("?action=getAll")
    suspend fun getAll(): ApiResponse
}