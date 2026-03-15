package com.sarvarbeksarparbayev.mystore.presentation.cart

import com.sarvarbeksarparbayev.mystore.domain.model.CartItem

data class CartState(
    val cartItems: List<CartItem> = emptyList(),
    val isLoading: Boolean = false,
    val subtotal: Double = 0.0,
)