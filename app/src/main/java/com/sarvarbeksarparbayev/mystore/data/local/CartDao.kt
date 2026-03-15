package com.sarvarbeksarparbayev.mystore.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(item: CartEntity)

    @Delete
    suspend fun removeFromCart(item: CartEntity)

    @Query("SELECT * FROM cart_items WHERE id = :id")
    suspend fun getItemById(id: Int): CartEntity?

    @Query("UPDATE cart_items SET quantity = :quantity WHERE id = :itemId")
    suspend fun updateQuantity(itemId: Int, quantity: Int)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

}