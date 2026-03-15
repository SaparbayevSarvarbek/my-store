package com.sarvarbeksarparbayev.mystore.data.remote.dto

import com.sarvarbeksarparbayev.mystore.domain.model.Rating

data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating,
)