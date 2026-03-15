package com.sarvarbeksarparbayev.mystore.presentation.product_detail

import com.sarvarbeksarparbayev.mystore.domain.model.Product

data class ProductDetailState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val error: String? = null
)