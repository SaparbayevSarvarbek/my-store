package com.sarvarbeksarparbayev.mystore.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sarvarbeksarparbayev.mystore.presentation.cart.CartScreen
import com.sarvarbeksarparbayev.mystore.presentation.product_detail.ProductDetailScreen
import com.sarvarbeksarparbayev.mystore.presentation.product_list.ProductListScreen

@Composable
fun MainNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            ProductListScreen(navController)
        }
        composable("detail/{productId}") {
            ProductDetailScreen(navController)
        }
        composable("cart") {
            CartScreen(
                navController = navController
            )
        }
    }
}