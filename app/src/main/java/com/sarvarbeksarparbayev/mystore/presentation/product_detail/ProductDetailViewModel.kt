package com.sarvarbeksarparbayev.mystore.presentation.product_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sarvarbeksarparbayev.mystore.data.local.CartDao
import com.sarvarbeksarparbayev.mystore.data.local.CartEntity
import com.sarvarbeksarparbayev.mystore.domain.model.Product
import com.sarvarbeksarparbayev.mystore.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val repository: ProductRepository,
    savedStateHandle: SavedStateHandle,
    private val cartDao: CartDao,
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailState())
    val state = _state.asStateFlow()

    init {
        val productId = savedStateHandle.get<String>("productId")?.toIntOrNull()
        if (productId != null) {
            loadProduct(productId)
        }
    }

    private fun loadProduct(id: Int) {
        viewModelScope.launch {
            _state.value = ProductDetailState(isLoading = true)
            try {
                val product = repository.getProductById(id)
                _state.value = ProductDetailState(product = product, isLoading = false)
            } catch (e: Exception) {
                _state.value = ProductDetailState(error = e.message, isLoading = false)
            }
        }
    }
    fun addToCart(product: Product, quantity: Int) {
        viewModelScope.launch {
            val cartEntity = CartEntity(
                id = product.id,
                title = product.title,
                price = product.price,
                imageUrl = product.imageUrl,
                quantity = quantity
            )
            cartDao.insertOrUpdate(cartEntity)
        }
    }
}