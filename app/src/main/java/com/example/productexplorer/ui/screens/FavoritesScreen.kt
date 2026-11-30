

package com.example.productexplorer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.productexplorer.data.local.ProductEntity
import com.example.productexplorer.viewmodel.ProductViewModel

@Composable
fun FavoritesScreen(
    viewModel: ProductViewModel
) {
    LaunchedEffect(Unit) {
        viewModel.loadFavorites()
    }

    val favoriteProducts = viewModel.favoriteProducts

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "My Favorite Products")

        if (favoriteProducts.isEmpty()) {
            Text(text = "No favorite products yet.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoriteProducts) { product ->
                    FavoriteProductItem(
                        product = product,
                        onRemoveClick = {
                            viewModel.removeFavorite(product)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteProductItem(
    product: ProductEntity,
    onRemoveClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = product.title)
        Text(text = "Price: $${product.price}")
        Text(text = product.category)

        Button(onClick = onRemoveClick) {
            Text(text = "Remove Favorite")
        }
    }
}
