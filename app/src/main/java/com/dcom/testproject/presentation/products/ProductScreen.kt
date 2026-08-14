package com.dcom.testproject.presentation.products

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.dcom.testproject.common.UiState
import com.dcom.testproject.presentation.products.components.ProductItem

@Composable
fun ProductScreen(
    modifier: Modifier,
    viewModel: ProductViewModel = hiltViewModel()
) {
    val state = viewModel.state.value

    Box(modifier = modifier.fillMaxSize()) {

        when (state) {
            is UiState.Idle -> {}
            is UiState.Loading -> {
                Box(
                    modifier = modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {
                    items(state.data.products) { item ->

                        ProductItem(item, modifier = Modifier)

                    }
                }
            }

            is UiState.Error -> {
                Text(text = state.message)
            }

        }
    }
}