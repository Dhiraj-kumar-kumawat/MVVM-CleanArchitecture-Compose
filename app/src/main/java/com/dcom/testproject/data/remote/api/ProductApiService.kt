package com.dcom.testproject.data.remote.api

import com.dcom.testproject.data.remote.dto.ProductObjectDto
import retrofit2.Response
import retrofit2.http.GET

interface ProductApiService {

    @GET("products")
    suspend fun getProducts(): Response<ProductObjectDto>
}