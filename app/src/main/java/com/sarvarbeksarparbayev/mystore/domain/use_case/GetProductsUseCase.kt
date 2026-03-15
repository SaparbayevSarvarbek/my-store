package com.sarvarbeksarparbayev.mystore.domain.use_case

import com.sarvarbeksarparbayev.mystore.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke() = repository.getProducts()
}