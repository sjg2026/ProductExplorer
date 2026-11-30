

package com.example.productexplorer.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.productexplorer.data.local.AppDatabase
import com.example.productexplorer.data.local.ProductEntity
import com.example.productexplorer.data.model.Product
import com.example.productexplorer.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    // Get the database
    private val database = AppDatabase.getDatabase(application)

    // Get the DAO and pass it to the repository
    private val repository = ProductRepository(database.productDao())

    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var favoriteProducts by mutableStateOf<List<ProductEntity>>(emptyList())
        private set


    // MILESTONE 1: Get products from API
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

    // MILESTONE 1: Search products through API
    fun searchProducts(query: String) {
        viewModelScope.launch {
            try {
                isLoading = true
                errorMessage = null

                Log.d(
                    "ProductAPI",
                    "Searching query='$query' at https://dummyjson.com/search?q=$query"
                )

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


    // MILESTONE 3: Load favorites from Room
    fun loadFavorites() {
        viewModelScope.launch {
            try {
                favoriteProducts = repository.getFavoriteProducts()

                Log.d(
                    "Favorites",
                    "Favorites loaded: ${favoriteProducts.size}"
                )
            } catch (e: Exception) {
                Log.e("Favorites", "Could not load favorites", e)
            }
        }
    }

    // MILESTONE 3: Save an API product as a favorite
    fun addFavorite(product: Product) {
        viewModelScope.launch {
            try {
                val favorite = ProductEntity(
                    id = product.id,
                    title = product.title,
                    description = product.description,
                    price = product.price,
                    category = product.category,
                    rating = product.rating,
                    thumbnail = product.thumbnail
                )

                repository.saveFavorite(favorite)

                // Refresh the favorites list
                loadFavorites()

                Log.d("Favorites", "Saved: ${product.title}")
            } catch (e: Exception) {
                Log.e("Favorites", "Could not save favorite", e)
            }
        }
    }

    // MILESTONE 3: Remove a favorite
    fun removeFavorite(product: ProductEntity) {
        viewModelScope.launch {
            try {
                repository.deleteFavorite(product)

                // Refresh the favorites list
                loadFavorites()

                Log.d("Favorites", "Removed: ${product.title}")
            } catch (e: Exception) {
                Log.e("Favorites", "Could not remove favorite", e)
            }
        }
    }


    fun testRoomDatabase() {
        viewModelScope.launch {
            try {
                Log.d("RoomTest", "Starting Room database test")


                val sampleProducts = listOf(
                    ProductEntity(
                        id = 9001,
                        title = "Test Phone",
                        description = "Sample phone for Room testing",
                        price = 299.99,
                        category = "smartphones",
                        rating = 4.5,
                        thumbnail = "test_phone.jpg"
                    ),
                    ProductEntity(
                        id = 9002,
                        title = "Test Laptop",
                        description = "Sample laptop for Room testing",
                        price = 799.99,
                        category = "laptops",
                        rating = 4.7,
                        thumbnail = "test_laptop.jpg"
                    ),
                    ProductEntity(
                        id = 9003,
                        title = "Test Headphones",
                        description = "Sample headphones for Room testing",
                        price = 99.99,
                        category = "audio",
                        rating = 4.2,
                        thumbnail = "test_headphones.jpg"
                    )
                )


                sampleProducts.forEach { product ->
                    repository.saveFavorite(product)
                }

                Log.d("RoomTest", "3 sample products inserted")

                // Retrieve all saved products
                val savedProducts = repository.getFavoriteProducts()

                Log.d("RoomTest", "Products retrieved: ${savedProducts.size}")

                savedProducts.forEach { product ->
                    Log.d(
                        "RoomTest",
                        "ID: ${product.id}, Title: ${product.title}, Price: ${product.price}"
                    )
                }

                // Delete one product
                val productToDelete = savedProducts.firstOrNull { it.id == 9001 }

                if (productToDelete != null) {
                    repository.deleteFavorite(productToDelete)
                    Log.d("RoomTest", "Deleted: ${productToDelete.title}")
                }

                // Retrieve the remaining products
                val remainingProducts = repository.getFavoriteProducts()

                Log.d("RoomTest", "Remaining products: ${remainingProducts.size}")

                remainingProducts.forEach { product ->
                    Log.d(
                        "RoomTest",
                        "Remaining -> ID: ${product.id}, Title: ${product.title}"
                    )
                }

            } catch (e: Exception) {
                Log.e("RoomTest", "Room database test failed", e)
            }
        }
    }

    fun checkSavedProducts() {
        viewModelScope.launch {
            try {
                val savedProducts = repository.getFavoriteProducts()

                Log.d("RoomTest", "Saved products after restart: ${savedProducts.size}")

                savedProducts.forEach { product ->
                    Log.d(
                        "RoomTest",
                        "Saved -> ID: ${product.id}, Title: ${product.title}"
                    )
                }

            } catch (e: Exception) {
                Log.e("RoomTest", "Could not retrieve saved products", e)
            }
        }
    }
}