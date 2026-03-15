package com.sarvarbeksarparbayev.mystore.presentation.product_list

import com.sarvarbeksarparbayev.mystore.domain.model.Product

data class ProductListState(
    val isLoading: Boolean = false,
    val allProducts: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val searchQuery: String = "",
    val error: String? = null
)