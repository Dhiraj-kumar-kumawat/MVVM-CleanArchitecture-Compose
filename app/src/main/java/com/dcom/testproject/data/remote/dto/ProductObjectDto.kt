package com.dcom.testproject.data.remote.dto

import com.dcom.testproject.domain.model.ProductObject
import kotlin.Int

data class ProductObjectDto(
    val limit: Int,
    val products: List<ProductDto>,
    val skip: Int,
    val total: Int
)

fun ProductObjectDto.toProduct(): ProductObject {
    return ProductObject(
        limit,
        products.map { it.toProduct() },
        skip,
        total
    )
}