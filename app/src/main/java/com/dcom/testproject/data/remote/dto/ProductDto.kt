package com.dcom.testproject.data.remote.dto

import com.dcom.testproject.domain.model.Product

data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val rating: Double
)

fun ProductDto.toProduct(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        rating = rating
    )
}