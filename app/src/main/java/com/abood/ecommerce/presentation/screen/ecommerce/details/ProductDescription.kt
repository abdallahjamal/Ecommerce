package com.abood.ecommerce.presentation.screen.ecommerce.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abood.ecommerce.domain.model.product.Product


@Composable
fun ProductDescription(product: Product) {
    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
