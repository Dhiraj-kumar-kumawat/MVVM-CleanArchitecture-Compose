package com.dcom.testproject.domain.use_case

import com.dcom.testproject.common.Resource
import com.dcom.testproject.domain.model.Product
import com.dcom.testproject.domain.model.ProductObject
import com.dcom.testproject.domain.repository.ProductRepository
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class GetProductUseCaseTest {
    @Mock
    lateinit var productRepository: ProductRepository
    private lateinit var getProductUseCase: GetProductUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        getProductUseCase = GetProductUseCase(productRepository)
    }

    @Test
    fun getProducts_success() = runTest {
        // Given
        val productList = listOf(
            Product(
                id = 1,
                title = "Mouse",
                price = 150.0,
                description = "Wireless Mouse",
                rating = 4.5
            )
        )

        val productObject = ProductObject(
            limit = 1,
            products = productList,
            skip = 0,
            total = 1
        )

        `when`(productRepository.getProduct())
            .thenReturn(Resource.Success(productObject))

        // When
        val result = getProductUseCase().toList()

        // Then
        // result[0] is Resource.Loading
        // result[1] is Resource.Success
        Assert.assertTrue(result[0] is Resource.Loading)
        Assert.assertTrue(result[1] is Resource.Success)
        val successResult = result[1] as Resource.Success
        Assert.assertEquals(1, successResult.data.products.size)
        Assert.assertEquals("Mouse", successResult.data.products[0].title)
    }
}