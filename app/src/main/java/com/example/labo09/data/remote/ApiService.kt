package com.example.labo09.data.remote

import com.example.labo09.data.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String = ""
    ): MealResponse
}
