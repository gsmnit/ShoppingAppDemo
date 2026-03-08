package com.example.shoppingappdemo.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shoppingappdemo.data.FakeStoreApi
import com.example.shoppingappdemo.data.NetworkProductDataSource
import com.example.shoppingappdemo.data.ProductRepository

// 1. Pass the required parameter into the Factory's constructor
class ProductViewModelFactory() : ViewModelProvider.Factory {

    // 2. Override the create method
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // 3. Check if the requested ViewModel is the one we know how to build
        if (modelClass.isAssignableFrom(ProductListViewModel::class.java)) {
            val productRepository = ProductRepository(
                NetworkProductDataSource(
                    FakeStoreApi.create()
                )
            )
            @Suppress("UNCHECKED_CAST")
            // 4. Return a new instance of our ViewModel with the parameter
            return ProductListViewModel(productRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}