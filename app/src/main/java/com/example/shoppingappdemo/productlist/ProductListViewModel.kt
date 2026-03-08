package com.example.shoppingappdemo.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingappdemo.data.Product
import com.example.shoppingappdemo.data.ProductRepository
import com.example.shoppingappdemo.util.Async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class ProductListUiState(
    val isLoading: Boolean = false,
    val userMessage:Int? = null,
    val products: List<Product> = emptyList()
)

class ProductListViewModel(repository: ProductRepository): ViewModel() {
    val productsAsync = flow {
        // 1. You can emit a loading state here if you are using a sealed class
        // 2. Call the suspend function
        val result = repository.getProducts()
        // 3. Emit the result into the Flow
        emit(result)
    }.map { Async.Success(it) }
        .catch<Async<List<Product>>> { emit(Async.Error(-1)) }

    val uiState = productsAsync.map { taskAsync ->
        when(taskAsync) {
            is Async.Loading -> ProductListUiState(isLoading = true)
            is Async.Error -> ProductListUiState(userMessage = taskAsync.errorMessage)
            is Async.Success -> ProductListUiState(products = taskAsync.data)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = ProductListUiState(isLoading = true)
    )
}