package com.sarvarbeksarparbayev.mystore.domain.model

data class Product(
    val id: Int,
    val title: String,
    val category:String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val rating: Rating
)