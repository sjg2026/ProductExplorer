
package com.example.productexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.productexplorer.ui.theme.ProductExplorerTheme
import com.example.productexplorer.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    private lateinit var productViewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Get the ViewModel
        productViewModel =
            ViewModelProvider(this)[ProductViewModel::class.java]

        // Make the API request only when the Activity is first created
        if (savedInstanceState == null) {
           // productViewModel.loadProducts()
            productViewModel.searchProducts("phone")
        }

        setContent {
            ProductExplorerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

//                    ProductApiTestScreen(
//                        viewModel = productViewModel,
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}

//@Composable
//fun ProductApiTestScreen(
//    viewModel: ProductViewModel,
//    modifier: Modifier = Modifier
//) {
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .verticalScroll(rememberScrollState())
//            .padding(16.dp)
//    ) {
//
//        Text("Product Explorer")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        when {
//            viewModel.isLoading -> {
//                Text("Loading products...")
//            }
//
//            viewModel.errorMessage != null -> {
//                Text("Error: ${viewModel.errorMessage}")
//            }
//
//            viewModel.products.isNotEmpty() -> {
//
//                Text("Products received: ${viewModel.products.size}")
//
//                Spacer(modifier = Modifier.height(12.dp))
//
//                viewModel.products.forEach { product ->
//
//                    Text("ID: ${product.id}")
//                    Text("Name: ${product.title}")
//                    Text("Price: $${product.price}")
//                    Text("Category: ${product.category}")
//
//                    Spacer(modifier = Modifier.height(16.dp))
//                }
//            }
//
//            else -> {
//                Text("No products found.")
//            }
//        }
//    }
//}
