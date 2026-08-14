package com.dcom.testproject.data.remote.repository

import com.dcom.testproject.common.Resource
import com.dcom.testproject.data.remote.api.ProductApiService
import com.dcom.testproject.data.remote.dto.ProductDto
import com.dcom.testproject.data.remote.dto.ProductObjectDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations
import retrofit2.Response

class ProductRepositoryImplTest {

    @Mock
    private lateinit var productApiService: ProductApiService
    private lateinit var productRepositoryImpl: ProductRepositoryImpl

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        productRepositoryImpl = ProductRepositoryImpl(productApiService)
    }

    @Test
    fun getProduct() = runTest {
        //Given
        val productList = listOf(
            ProductDto(
                id = 1,
                title = "Mouse",
                price = 150.0,
                description = "Mouse",
                rating = 2.3
            )
        )
        val productObject = ProductObjectDto(
            limit = 1,
            products = productList,
            skip = 0,
            total = 1
        )
        `when`(productApiService.getProducts()).thenReturn(Response.success(productObject))

        //When
        val result = productRepositoryImpl.getProduct()

        //Then
        Assert.assertEquals(1, (result as Resource.Success).data.products.size)

    }
}