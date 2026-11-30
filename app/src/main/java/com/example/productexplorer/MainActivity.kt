
package com.example.productexplorer

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.productexplorer.ui.screens.ProductScreen
import com.example.productexplorer.ui.screens.FavoritesScreen
import com.example.productexplorer.ui.theme.ProductExplorerTheme
import com.example.productexplorer.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    private lateinit var productViewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("MainActivityTest", "MainActivity started")

        enableEdgeToEdge()

        productViewModel =
            ViewModelProvider(this)[ProductViewModel::class.java]

        setContent {
            ProductExplorerTheme {
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry =
                                navController.currentBackStackEntryAsState()

                            val currentRoute =
                                navBackStackEntry.value?.destination?.route

                            NavigationBarItem(
                                selected = currentRoute == "products",
                                onClick = {
                                    navController.navigate("products") {
                                        launchSingleTop = true
                                        popUpTo("products") {
                                            inclusive = false
                                        }
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = Icons.Default.Home,
                                        contentDescription = "Products"
                                    )
                                },
                                label = { Text("Products") }
                            )

                            NavigationBarItem(
                                selected = currentRoute == "favorites",
                                onClick = {
                                    navController.navigate("favorites") {
                                        launchSingleTop = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = Icons.Default.Favorite,
                                        contentDescription = "Favorites"
                                    )
                                },
                                label = { Text("Favorites") }
                            )
                        }
                    }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "products",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("products") {
                            ProductScreen(
                                viewModel = productViewModel
                            )
                        }

                        composable("favorites") {
                            FavoritesScreen(
                                viewModel = productViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}
