package com.example.shoppingappdemo.data

class ProductRepository(private val dataSource: NetworkProductDataSource) {
    suspend fun getProducts(): List<Product> {
        return dataSource.getProducts()
    }
}