package com.sarvarbeksarparbayev.mystore.data.mapper


import com.sarvarbeksarparbayev.mystore.data.local.CartEntity
import com.sarvarbeksarparbayev.mystore.domain.model.CartItem

fun CartItem.toEntity(): CartEntity {
    return CartEntity(
        id = id,
        title = title,
        price = price,
        imageUrl = imageUrl,
        quantity = quantity
    )
}

fun CartEntity.toDomain(): CartItem {
    return CartItem(
        id = id,
        title = title,
        price = price,
        imageUrl = imageUrl,
        quantity = quantity
    )
}