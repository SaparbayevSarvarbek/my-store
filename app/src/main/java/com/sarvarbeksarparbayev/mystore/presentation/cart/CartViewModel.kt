package com.sarvarbeksarparbayev.mystore.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sarvarbeksarparbayev.mystore.domain.model.CartItem
import com.sarvarbeksarparbayev.mystore.domain.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: CartRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state = _state.asStateFlow()

    init {
        loadCartItems()
    }

    private fun loadCartItems() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            repository.getCartItems().collect { items ->
                val newSubtotal = items.sumOf { it.price * it.quantity }
                _state.update { it.copy(cartItems = items, subtotal = newSubtotal) }
            }
        }
    }
    fun increaseQuantity(item: CartItem) {
        viewModelScope.launch { repository.updateQuantity(item.id, item.quantity + 1) }
    }

    fun decreaseQuantity(item: CartItem) {
        viewModelScope.launch {
            if (item.quantity > 1) {
                repository.updateQuantity(item.id, item.quantity - 1)
            } else {
                repository.removeFromCart(item)
            }
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            repository.removeFromCart(item)
        }
    }
}