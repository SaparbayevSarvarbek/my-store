package com.sarvarbeksarparbayev.mystore.data.repository

import com.sarvarbeksarparbayev.mystore.data.mapper.toDomain
import com.sarvarbeksarparbayev.mystore.data.remote.FakeStoreApi
import com.sarvarbeksarparbayev.mystore.domain.model.Product
import com.sarvarbeksarparbayev.mystore.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: FakeStoreApi
) : ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return api.getProducts().map { it.toDomain() }
    }

    override suspend fun getProductById(id: Int): Product {
        val dto = api.getProductById(id)
        return dto.toDomain()
    }

}