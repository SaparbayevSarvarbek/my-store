package com.sarvarbeksarparbayev.mystore.domain.repository

import com.sarvarbeksarparbayev.mystore.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getCartItems(): Flow<List<CartItem>>
    suspend fun addToCart(item: CartItem)
    suspend fun removeFromCart(item: CartItem)
    suspend fun updateQuantity(itemId: Int, quantity: Int)
}
