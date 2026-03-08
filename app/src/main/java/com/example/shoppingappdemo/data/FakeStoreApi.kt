package com.example.shoppingappdemo.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface FakeStoreApi {
    @GET("products")
    suspend fun getProducts(): List<Product>

    companion object {
        private const val BASE_URL = "https://fakestoreapi.com/"

        fun create(): FakeStoreApi {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(FakeStoreApi::class.java)
        }
    }
}