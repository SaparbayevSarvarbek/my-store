package com.sarvarbeksarparbayev.mystore.data.repository

import com.sarvarbeksarparbayev.mystore.data.local.CartDao
import com.sarvarbeksarparbayev.mystore.data.mapper.toDomain
import com.sarvarbeksarparbayev.mystore.data.mapper.toEntity
import com.sarvarbeksarparbayev.mystore.domain.model.CartItem
import com.sarvarbeksarparbayev.mystore.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val cartDao: CartDao
) : CartRepository {

    override fun getCartItems(): Flow<List<CartItem>> {
        return cartDao.getCartItems().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addToCart(item: CartItem) {
        cartDao.insertOrUpdate(item.toEntity())
    }

    override suspend fun removeFromCart(item: CartItem) {
        cartDao.removeFromCart(item.toEntity())
    }
    override suspend fun updateQuantity(itemId: Int, quantity: Int) {
        cartDao.updateQuantity(itemId, quantity)
    }
}