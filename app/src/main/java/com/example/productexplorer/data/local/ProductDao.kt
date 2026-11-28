

package com.example.productexplorer.data.local


import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Query("SELECT * FROM favorite_products")
    suspend fun getAllSavedProducts(): List<ProductEntity>

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_products WHERE id = :productId)")
    suspend fun isProductSaved(productId: Int): Boolean
}
