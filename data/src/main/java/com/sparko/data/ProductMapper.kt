package com.sparko.data

import com.sparko.matule.domain.Product
import com.sparko.network.ProductDto

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        category = category,
        price = price,
        description = description,
    )
}