package com.abood.ecommerce.presentation.screen.ecommerce.search

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.presentation.common.HandleResultUI
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.product.EmptyState
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.product.ErrorState
import com.abood.ecommerce.presentation.screen.ecommerce.home.common.product.ProductListItem
import com.abood.ecommerce.presentation.viewmodel.ecommerce.home.HomeViewModel



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductSearchScreen(
    onProductClick: (Product) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchText = remember { mutableStateOf("") }
    val selectedCategorySlug = remember { mutableStateOf<String?>(null) }

    val allProducts = (uiState.productsState as? UiState.Success)?.data ?: emptyList()

    val filteredProducts = remember(searchText.value, selectedCategorySlug.value, allProducts) {
        allProducts
            .filter { product ->
                (selectedCategorySlug.value == null || product.category.slug == selectedCategorySlug.value)
            }
            .filter { product ->
                searchText.value.isNotBlank() &&
                        product.name.contains(searchText.value.trim(), ignoreCase = true)
            }
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val visible = remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible.value = true }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
                .padding(padding)
        ) {
            HandleResultUI(
                state = uiState.productsState,
                loadingContent = {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                },
                errorContent = { throwable ->
                    ErrorState(message = throwable.message ?: "Unexpected error")
                },
                successContent = {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // SearchBar
                        item {
                            AnimatedVisibility(
                                visible = visible.value,
                                enter = slideInVertically(tween(400)) + fadeIn(tween(400))
                            ) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    elevation = CardDefaults.cardElevation(6.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    SearchBar(
                                        text = searchText.value,
                                        onTextChange = { searchText.value = it },
                                        onClearClick = { searchText.value = "" }
                                    )
                                }
                            }
                        }

                        if (searchText.value.isBlank()) {
                            item {
                                EmptyState(message = "Start typing to search for products...")
                            }
                        } else {
                            // Filter chips
                            (uiState.categories as? UiState.Success)?.data?.let { categories ->
                                item {
                                    FilterChipRow(
                                        categories = categories,
                                        selectedSlug = selectedCategorySlug.value,
                                        onCategorySelected = { selectedCategorySlug.value = it }
                                    )
                                }
                            }

                            if (filteredProducts.isEmpty()) {
                                item {
                                    EmptyState(message = "No products found for '${searchText.value}'")
                                }
                            } else {
                                item {
                                    Text(
                                        text = "${filteredProducts.size} results found",
                                        modifier = Modifier.padding(start = 4.dp, top = 8.dp, bottom = 8.dp),
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                        )
                                    )
                                }

                                items(filteredProducts, key = { it.id }) { product ->
                                    ProductListItem(
                                        product = product,
                                        onClick = { onProductClick(product) }
                                    )
                                }

                            }
                        }
                    }
                }
            )
        }
    }
}
