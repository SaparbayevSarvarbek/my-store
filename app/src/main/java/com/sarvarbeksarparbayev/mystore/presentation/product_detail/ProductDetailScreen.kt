package com.sarvarbeksarparbayev.mystore.presentation.product_detail

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.sarvarbeksarparbayev.mystore.presentation.components.ProductDetailContent
import com.sarvarbeksarparbayev.mystore.presentation.components.ProductDetailShimmer

@Composable
fun ProductDetailScreen(
    navController: NavController,
    viewModel: ProductDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context= LocalContext.current
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    when {
        state.isLoading -> {
            ProductDetailShimmer()
        }

        state.product != null -> {
            ProductDetailContent(
                state = state,
                onBack = { navController.popBackStack() },
                onAddToCart = { selectedQuantity ->
                    state.product?.let { product ->
                        viewModel.addToCart(product, selectedQuantity)
                        Toast.makeText(context, "Savatga qo'shildi", Toast.LENGTH_SHORT).show()
                    }
                },
                onQuantityChange = { quantity = it },
                quantity = quantity,
            )
        }

        else -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Product not found")
            }
        }
    }
}