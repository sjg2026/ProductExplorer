

package com.example.productexplorer.data.repository

import com.example.productexplorer.data.model.Product
import com.example.productexplorer.data.remote.RetrofitInstance
import com.example.productexplorer.data.local.ProductDao
import com.example.productexplorer.data.local.ProductEntity

class ProductRepository(
    private val productDao: ProductDao
) {

    // MILESTONE 1: Get products from API
    suspend fun getProducts(): List<Product> {
        return RetrofitInstance.api.getProducts().products
    }

    // MILESTONE 1: Search products using API
    suspend fun searchProducts(query: String): List<Product> {
        return RetrofitInstance.api.searchProducts(query).products
    }

    // MILESTONE 2: Save a product in Room
    suspend fun saveFavorite(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    // MILESTONE 2: Get all saved favorite products
    suspend fun getFavoriteProducts(): List<ProductEntity> {
        return productDao.getAllSavedProducts()
    }

    // MILESTONE 2: Delete a saved favorite product
    suspend fun deleteFavorite(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    // MILESTONE 2: Check whether a product is saved
    suspend fun isFavorite(productId: Int): Boolean {
        return productDao.isProductSaved(productId)
    }
}