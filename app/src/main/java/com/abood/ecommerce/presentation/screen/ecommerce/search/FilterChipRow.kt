package com.abood.ecommerce.presentation.screen.ecommerce.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.abood.ecommerce.domain.model.category.Category

@Composable
fun FilterChipRow(
    categories: List<Category>,
    selectedSlug: String?,
    onCategorySelected: (String?) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            FilterChip(
                label = "All",
                selected = selectedSlug == null,
                onClick = { onCategorySelected(null) }
            )
        }
        items(categories) { category ->
            FilterChip(
                label = category.name,
                selected = selectedSlug == category.slug,
                onClick = { onCategorySelected(category.slug) }
            )
        }
    }
}