package com.dcom.testproject.domain.model

data class ProductObject(
    val limit: Int,
    val products: List<Product>,
    val skip: Int,
    val total: Int
)

