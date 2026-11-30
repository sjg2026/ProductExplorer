
package com.example.productexplorer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.productexplorer.data.model.Product
import com.example.productexplorer.viewmodel.ProductViewModel
import androidx.compose.runtime.LaunchedEffect


@Composable
fun ProductScreen(
    viewModel: ProductViewModel,
    modifier: Modifier = Modifier
) {
    var searchText by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadProducts()
    }
    val products = viewModel.products
    val isLoading = viewModel.isLoading
    val errorMessage = viewModel.errorMessage

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(text = "Product Explorer")

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search products") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (searchText.isBlank()) {
                    viewModel.loadProducts()
                } else {
                    viewModel.searchProducts(searchText)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        if (isLoading) {
            CircularProgressIndicator()
        }

        if (errorMessage != null) {
            Text(text = "Error: $errorMessage")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products) { product ->
                ProductItem(
                    product = product,
                    onFavoriteClick = {
                        viewModel.addFavorite(product)
                    }
                )
            }
        }
    }
}

@Composable
fun ProductItem(
    product: Product,
    onFavoriteClick: () -> Unit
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

        Button(onClick = onFavoriteClick) {
            Text("Add to Favorites")
        }
    }
}


