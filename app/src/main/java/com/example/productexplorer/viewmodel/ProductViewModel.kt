

package com.example.productexplorer.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productexplorer.data.model.Product
import com.example.productexplorer.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadProducts() {

        viewModelScope.launch {

            try {
                isLoading = true
                errorMessage = null

                Log.d("ProductAPI", "Starting API request")

                val result = repository.getProducts()

                products = result

                Log.d("ProductAPI", "Products received: ${result.size}")

                result.forEach { product ->
                    Log.d(
                        "ProductAPI",
                        "ID: ${product.id}, Name: ${product.title}, Price: ${product.price}"
                    )
                }

            } catch (e: Exception) {

                errorMessage = e.message ?: "Something went wrong"

                Log.e("ProductAPI", "API request failed", e)

            } finally {

                isLoading = false
            }
        }
    }
    fun searchProducts(query: String) {
        viewModelScope.launch {
            try {
                isLoading = true
                errorMessage = null

                Log.d("ProductAPI", "Searching query='$query' at https://dummyjson.com/search?q=$query")

                val result = repository.searchProducts(query)

                products = result

                Log.d("ProductAPI", "Search results for '$query': ${result.size} products")

                result.forEach { product ->
                    Log.d(
                        "ProductAPI",
                        "Search Match -> ID: ${product.id}, Name: ${product.title}, Price: $${product.price}"
                    )
                }
            } catch (e: Exception) {
                errorMessage = e.message ?: "Search failed"
                Log.e("ProductAPI", "Search request failed", e)
            } finally {
                isLoading = false
            }
        }
    }
}
