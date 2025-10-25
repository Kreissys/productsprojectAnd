package com.example.productosapp.network

import com.example.productosapp.model.ProductsResponse
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}
