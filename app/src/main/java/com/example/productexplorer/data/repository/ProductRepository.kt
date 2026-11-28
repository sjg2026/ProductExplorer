

package com.example.productexplorer.data.repository

import com.example.productexplorer.data.model.Product
import com.example.productexplorer.data.remote.RetrofitInstance

class ProductRepository {

    suspend fun getProducts(): List<Product> {

        return RetrofitInstance.api.getProducts().products

    }

    suspend fun searchProducts(query: String): List<Product> {

        return RetrofitInstance.api.searchProducts(query).products
    }
}