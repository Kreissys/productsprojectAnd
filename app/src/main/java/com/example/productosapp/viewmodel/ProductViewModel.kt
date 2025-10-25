package com.example.productosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productosapp.model.Product
import com.example.productosapp.network.ProductApiService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf

class ProductViewModel : ViewModel() {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(ProductApiService::class.java)

    var products = mutableStateListOf<Product>()
        private set

    var selectedProduct by mutableStateOf<Product?>(null)
        private set

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            try {
                val response = api.getProducts()
                products.clear()
                products.addAll(response.products)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun selectProduct(product: Product?) {
        selectedProduct = product
    }
}
