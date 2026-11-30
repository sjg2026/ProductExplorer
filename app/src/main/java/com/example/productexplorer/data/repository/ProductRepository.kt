

package com.example.productexplorer.data.repository

import com.example.productexplorer.data.model.Product
import com.example.productexplorer.data.remote.RetrofitInstance
import com.example.productexplorer.data.local.ProductDao
import com.example.productexplorer.data.local.ProductEntity

class ProductRepository(
    private val productDao: ProductDao
) {

    suspend fun getProducts(): List<Product> {
        return RetrofitInstance.api.getProducts().products
    }

    suspend fun searchProducts(query: String): List<Product> {
        return RetrofitInstance.api.searchProducts(query).products
    }

    suspend fun saveFavorite(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    suspend fun getFavoriteProducts(): List<ProductEntity> {
        return productDao.getAllSavedProducts()
    }

    suspend fun deleteFavorite(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    suspend fun isFavorite(productId: Int): Boolean {
        return productDao.isProductSaved(productId)
    }
}