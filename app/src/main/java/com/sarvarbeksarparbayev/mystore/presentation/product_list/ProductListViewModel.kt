package com.sarvarbeksarparbayev.mystore.presentation.product_list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sarvarbeksarparbayev.mystore.data.local.CartDao
import com.sarvarbeksarparbayev.mystore.data.local.CartEntity
import com.sarvarbeksarparbayev.mystore.domain.model.CartItem
import com.sarvarbeksarparbayev.mystore.domain.model.Product
import com.sarvarbeksarparbayev.mystore.domain.repository.CartRepository
import com.sarvarbeksarparbayev.mystore.domain.use_case.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val cartRepository: CartRepository,
    private val cartDao: CartDao
) : ViewModel() {
    private val _state = MutableStateFlow(ProductListState())
    val state = _state.asStateFlow()

    init {
        loadProducts()
    }

    private fun loadProducts() {

        viewModelScope.launch {
            _state.value = ProductListState(isLoading = true)
            try {
                val data = getProductsUseCase()
                Log.e("Listlar ro'yhati", data.toString())
                _state.value =
                    ProductListState(allProducts = data, filteredProducts = data, isLoading = false)
            } catch (e: Exception) {
                Log.e("Listlar ro'yhati", e.toString())
                _state.value = ProductListState(error = e.message, isLoading = false)
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _state.update { currentState ->
            val filtered = if (query.isBlank()) {
                currentState.allProducts
            } else {
                currentState.allProducts.filter {
                    it.title.contains(query, ignoreCase = true)
                }
            }
            currentState.copy(searchQuery = query, filteredProducts = filtered)
        }
    }

    fun addToCart(product: Product,quality: Int) {
        viewModelScope.launch {
            val existingItem = cartDao.getItemById(product.id)
            val newQuantity = (existingItem?.quantity ?: 0) + quality
            val cartEntity = CartEntity(
                id = product.id,
                title = product.title,
                price = product.price,
                imageUrl = product.imageUrl,
                quantity = newQuantity
            )
            cartDao.insertOrUpdate(cartEntity)
        }
    }
}