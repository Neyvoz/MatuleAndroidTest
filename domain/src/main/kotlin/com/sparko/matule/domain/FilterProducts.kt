package com.sparko.matule.domain

fun filterProducts(
    product: List<Product>,
    query: String,
    category: String
): List<Product> {
    val productCategory = when (category) {
        "Мужчинам" -> "Мужская одежда"
        "Женщинам" -> "Женская одежда"
        else -> null
    }
    return product.filter {product ->
        val matchQuery = query.isBlank() ||
                product.title.contains(query, ignoreCase = true) ||
                product.description.contains(query, ignoreCase = true)
        val matchCategory = productCategory == null ||
                product.category == productCategory
        matchQuery && matchCategory
    }
}