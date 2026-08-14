package com.dcom.testproject.domain.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val rating: Double
)