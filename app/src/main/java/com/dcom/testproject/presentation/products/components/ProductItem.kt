package com.dcom.testproject.presentation.products.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dcom.testproject.domain.model.Product

@Composable
fun ProductItem(
    item: Product,
    modifier: Modifier
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Text(text = item.title)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = item.price.toString())
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = item.description)
    }

}