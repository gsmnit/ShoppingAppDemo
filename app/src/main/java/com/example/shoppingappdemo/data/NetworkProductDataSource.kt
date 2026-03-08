package com.example.shoppingappdemo.data

class NetworkProductDataSource(private val api: FakeStoreApi) {
    suspend fun getProducts(): List<Product> {
        return api.getProducts()
    }
}