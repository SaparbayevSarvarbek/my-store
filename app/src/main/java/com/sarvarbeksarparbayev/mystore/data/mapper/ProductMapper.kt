package com.sarvarbeksarparbayev.mystore.data.mapper

import com.sarvarbeksarparbayev.mystore.data.remote.dto.ProductDto
import com.sarvarbeksarparbayev.mystore.domain.model.Product

fun ProductDto.toDomain() = Product(
    id = id,
    title = title,
    category=category,
    description=description,
    price = price,
    imageUrl = image,
    rating = rating
)