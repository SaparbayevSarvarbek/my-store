package com.sarvarbeksarparbayev.mystore.domain.model

data class CartItem(
    val id: Int,
    val title: String,
    val price: Double,
    val imageUrl: String,
    val quantity: Int
)