package com.abood.ecommerce.presentation.common

import com.abood.ecommerce.domain.model.category.Category
import com.abood.ecommerce.domain.model.product.Product

data class HomeUiState(
    val productsState: UiState<List<Product>> = UiState.Loading,
    val categories: UiState<List<Category>> = UiState.Loading,
    val selectedCategorySlug: String? = null,
)
