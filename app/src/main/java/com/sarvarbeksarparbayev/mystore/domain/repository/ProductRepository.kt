package com.sarvarbeksarparbayev.mystore.domain.repository


import com.sarvarbeksarparbayev.mystore.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductById(id: Int): Product
}