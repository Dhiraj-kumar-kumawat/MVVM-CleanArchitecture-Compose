package com.dcom.testproject.domain.repository

import com.dcom.testproject.common.Resource
import com.dcom.testproject.domain.model.ProductObject

interface ProductRepository {

    suspend fun getProduct(): Resource<ProductObject>

}