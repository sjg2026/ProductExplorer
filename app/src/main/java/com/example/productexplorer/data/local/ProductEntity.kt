

package com.example.productexplorer.data.local



import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "favorite_products")
data class ProductEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val rating: Double,
    val thumbnail: String
)
