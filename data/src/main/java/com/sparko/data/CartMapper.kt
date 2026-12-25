package com.sparko.data

import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.Product

fun CartItem.toStored() = CartItemStored(
    productId = product.id,
    title = product.title,
    category = product.category,
    price = product.price,
    description = product.description,
    quantity = quantity,
)

fun CartItemStored.toDomain() = CartItem(
    product = Product(
        id = productId,
        title = title,
        category = category,
        price = price,
        description = description,
    ),
    quantity = quantity,
)