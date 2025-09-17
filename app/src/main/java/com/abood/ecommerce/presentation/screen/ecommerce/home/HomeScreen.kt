package com.abood.ecommerce.presentation.screen.ecommerce.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.ecommerce.domain.model.category.Category
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.presentation.common.HandleResultUI
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.NewReleaseSlider
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.SectionHeader
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.category.CategoriesSection
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.product.ProductsList
import com.abood.ecommerce.presentation.viewmodel.ecommerce.home.HomeViewModel




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onCategoryClick: (Category) -> Unit = {},
    onProductClick: (Product) -> Unit = {},
    seeAllClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Home") }) }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {

            item {
                NewReleaseSlider()
            }

            item {
                HandleResultUI(
                    state = uiState.categories,
                    loadingContent = {  Text("Loading categories...") },
                    errorContent = { Text("Error: ${it.message}") }
                ) { categories ->
                    CategoriesSection(
                        categories = categories,
                        onCategoryClick = onCategoryClick,
                        seeAllClick = seeAllClick
                    )
                }
            }

            item {
                SectionHeader(
                    title = "Latest Products",
                    onClick = seeAllClick
                )
            }

            item {
                HandleResultUI(
                    state = uiState.productsState,
                    loadingContent = {  Text("Loading products...") },
                    errorContent = { Text("Error: ${it.message}") }
                ) { products ->
                    ProductsList(
                        products = products,
                        onProductClick = onProductClick
                    )
                }
            }
        }
    }
}
