package com.dcom.testproject.domain.use_case

import com.dcom.testproject.common.Constants
import com.dcom.testproject.common.Resource
import com.dcom.testproject.common.map
import com.dcom.testproject.domain.model.ProductObject
import com.dcom.testproject.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Resource<ProductObject>> = flow {
        emit(Resource.Loading)
        val result = repository.getProduct().map { productObject ->
            productObject.copy(
                products = productObject.products
                    .filter { it.price > Constants.MIN_PRODUCT_PRICE }
                    .sortedByDescending { it.price }
            )
        }
        emit(result)
    }
}