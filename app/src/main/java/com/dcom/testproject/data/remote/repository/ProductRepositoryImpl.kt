package com.dcom.testproject.data.remote.repository

import com.dcom.testproject.common.Resource
import com.dcom.testproject.data.remote.api.ProductApiService
import com.dcom.testproject.data.remote.dto.ProductObjectDto
import com.dcom.testproject.data.remote.dto.toProduct
import com.dcom.testproject.domain.model.ProductObject
import com.dcom.testproject.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productApiService: ProductApiService
) : ProductRepository {
    override suspend fun getProduct(): Resource<ProductObject> {
        return try {
            val response = productApiService.getProducts()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body.toProduct())
                } else {
                    Resource.Error("Empty response body")
                }
            } else {
                Resource.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "An unexpected error occured")
        }
    }
}