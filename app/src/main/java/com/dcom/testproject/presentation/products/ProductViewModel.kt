package com.dcom.testproject.presentation.products

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dcom.testproject.common.Resource
import com.dcom.testproject.common.UiState
import com.dcom.testproject.domain.model.ProductObject
import com.dcom.testproject.domain.use_case.GetProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productUseCase: GetProductUseCase
) : ViewModel() {

    private val _state = mutableStateOf<UiState<ProductObject>>(UiState.Idle)
    val state: State<UiState<ProductObject>> = _state

    init {
        getProducts()
    }

    private fun getProducts() {
        productUseCase().onEach { result ->

            when (result) {
                is Resource.Loading -> {
                    _state.value = UiState.Loading
                }

                is Resource.Success -> {
                    _state.value = UiState.Success(result.data)
                }

                is Resource.Error -> {
                    _state.value = UiState.Error(message = result.message, code = result.code)
                }

            }
        }.launchIn(viewModelScope)
    }

}