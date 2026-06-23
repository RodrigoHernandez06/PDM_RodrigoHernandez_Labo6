package com.example.labo09.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labo09.data.model.Meal
import com.example.labo09.data.remote.RetrofitInstance
import kotlinx.coroutines.launch
import java.io.IOException

class MealViewModel : ViewModel() {

    var meals by mutableStateOf<List<Meal>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadMeals()
    }

    fun loadMeals(query: String = "") {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitInstance.api.searchMeals(query)
                meals = response.meals ?: emptyList()
            } catch (e: IOException) {
                errorMessage = "Sin conexión a Internet. Verifica tu red e intenta de nuevo."
            } catch (e: Exception) {
                errorMessage = "Error inesperado: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }
}