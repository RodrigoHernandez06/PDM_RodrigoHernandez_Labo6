package com.example.labo09.data.model

import com.google.gson.annotations.SerializedName

data class Meal(
    @SerializedName("idMeal")
    val id: String,

    @SerializedName("strMeal")
    val name: String,

    @SerializedName("strCategory")
    val category: String?,

    @SerializedName("strArea")
    val area: String?,

    @SerializedName("strMealThumb")
    val thumbnailUrl: String?
)

data class MealResponse(
    @SerializedName("meals")
    val meals: List<Meal>?
)
