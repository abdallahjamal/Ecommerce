package com.abood.ecommerce.presentation.screen.ecommerce.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.User
import com.abood.ecommerce.domain.model.category.Category
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.domain.model.product.Rating
import com.abood.ecommerce.domain.model.review.Review
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.screen.ecommerce.details.review.AddReviewSection
import com.abood.ecommerce.presentation.screen.ecommerce.details.review.ProductReviewsSection
import com.abood.ecommerce.presentation.viewmodel.ecommerce.cart.CartViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.order.OrdersViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.profile.ProfileViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.review.ReviewViewModel
import com.abood.ecommerce.ui.theme.ECommerceTheme
import kotlinx.coroutines.flow.collectLatest
import java.util.Date




//// دالة العرض الرئيسية
//@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3Api::class)
//@Composable
//fun ProductDetailsScreen(
//    product: Product,
//    onBackClick: () -> Unit,
//    onFavoriteClick: (Product) -> Unit,
//    onSuccessAddToCart: () -> Unit,
//    cartViewModel: CartViewModel = hiltViewModel()
//) {
//
//    val uiState by cartViewModel.uiState.collectAsState()
//
//
//    val snackbarHostState = remember { SnackbarHostState() }
//    var quantity by remember { mutableStateOf(1) }
//    var selectedTabIndex by remember { mutableStateOf(0) }
//    val tabs = listOf("الوصف", "التقييمات")
//
//    var isAddReviewSheetOpen by remember { mutableStateOf(false) }
//
//
//
//
//    LaunchedEffect(Unit) {
//        cartViewModel.eventFlow.collectLatest { event ->
//            if (event is UiEvent.ShowSnackbar) {
//                snackbarHostState.showSnackbar(event.message)
//            }
//        }
//    }
//
//
//
//    Scaffold(
//        snackbarHost = { SnackbarHost(snackbarHostState) },
//        containerColor = MaterialTheme.colorScheme.background
//    ) { paddingValues ->
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues),
//        ) {
//            item {
//                ProductImageWithTopBar(
//                    product = product,
//                    onBackClick = onBackClick,
//                    onFavoriteClick = onFavoriteClick
//                )
//            }
//
//            // كارد التفاصيل
//            item {
//                Card(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 16.dp)
//                        .offset(y = (-32).dp),
//                    shape = RoundedCornerShape(28.dp),
//                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
//                    elevation = CardDefaults.cardElevation(8.dp)
//                ) {
//                    Column(modifier = Modifier.padding(20.dp)) {
//                        ProductInfo(product = product)
//
//                        Spacer(modifier = Modifier.height(16.dp))
//
//                        ProductTabs(
//                            tabs = tabs,
//                            selectedTabIndex = selectedTabIndex,
//                            onTabSelected = { selectedTabIndex = it }
//                        )
//
//                        Spacer(modifier = Modifier.height(16.dp))
//
//                        when (selectedTabIndex) {
//                            0 -> {
//                                ProductTags(tags = product.tags)
//                                Spacer(modifier = Modifier.height(12.dp))
//                                ProductDescription(product = product)
//                                Spacer(modifier = Modifier.height(24.dp))
//                                AddToCartSection(
//                                    quantity = quantity,
//                                    onQuantityChange = { quantity = it },
//                                    isLoading = uiState.addToCartState is UiState.Loading,
//                                    onAddToCartClick = {
//                                        cartViewModel.addToCart(product.id, quantity){
//                                            onSuccessAddToCart()
//                                        }
//                                    }
//                                )
//                            }
//                            1 -> {
//                                ProductReviewsSection(
//                                    product = product,
//                                    reviews = fakeReviews,
//                                    onAddReviewClick = { isAddReviewSheetOpen = true }
//                                )
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//
//    // نافذة BottomSheet لكتابة التقييم
//    if (isAddReviewSheetOpen) {
//        ModalBottomSheet(
//            onDismissRequest = { isAddReviewSheetOpen = false },
//            containerColor = MaterialTheme.colorScheme.surface
//        ) {
//            AddReviewSection(
//                onSendReview = { rating, comment ->
//
//                    isAddReviewSheetOpen = false
//                },
//                productSlug = product.slug,
//                modifier = Modifier.padding(bottom = 32.dp)
//            )
//        }
//    }
//}





@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    product: Product,
    onBackClick: () -> Unit,
    onFavoriteClick: (Product) -> Unit,
    onSuccessAddToCart: () -> Unit,
    cartViewModel: CartViewModel = hiltViewModel(),
    reviewViewModel: ReviewViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel(),
    ordersViewModel: OrdersViewModel = hiltViewModel()
) {
    val cartUiState by cartViewModel.uiState.collectAsState()
    val reviewUiState by reviewViewModel.uiState.collectAsState()
    val profileUiState by profileViewModel.profileUiState.collectAsState()
    val ordersState by ordersViewModel.uiState.collectAsState()

    val reviewsState = reviewUiState.reviewsState
    val addReviewState = reviewUiState.addReviewState

    val currentUser = when(profileUiState) {
        is UiState.Success -> (profileUiState as UiState.Success<User>).data.username
        else -> null
    }

    val reviews = when(reviewsState) {
        is UiState.Success -> (reviewsState as UiState.Success<List<Review>>).data
        else -> emptyList()
    }

    val hasReviewed = currentUser?.let { username ->
        reviews.any { it.user == username }
    } ?: false

    // ===== تحقق من المنتجات التي تم شراؤها وكتكتمل =====
    val purchasedProducts = ordersState.orders
        .filter { it.status == "Completed" }
        .flatMap { it.items }
        .map { it.product.id }

    val canReview = purchasedProducts.contains(product.id) && !hasReviewed

    val snackbarHostState = remember { SnackbarHostState() }
    var quantity by remember { mutableStateOf(1) }
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Description", "Ratings")
    var isAddReviewSheetOpen by remember { mutableStateOf(false) }

    LaunchedEffect(product.slug) {
        reviewViewModel.getReviews(product.slug)
        ordersViewModel.loadOrders() // جلب الطلبات الحالية للمستخدم
    }

    LaunchedEffect(Unit) {
        cartViewModel.eventFlow.collectLatest { event ->
            if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
        }
        reviewViewModel.eventFlow.collectLatest { event ->
            if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            item {
                ProductImageWithTopBar(
                    product = product,
                    onBackClick = onBackClick,
                    onFavoriteClick = onFavoriteClick
                )
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .offset(y = (-32).dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        ProductInfo(product = product)

                        Spacer(modifier = Modifier.height(16.dp))

                        ProductTabs(
                            tabs = tabs,
                            selectedTabIndex = selectedTabIndex,
                            onTabSelected = { selectedTabIndex = it }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        when(selectedTabIndex) {
                            0 -> {
                                ProductTags(tags = product.tags)
                                Spacer(modifier = Modifier.height(12.dp))
                                ProductDescription(product = product)
                                Spacer(modifier = Modifier.height(24.dp))
                                AddToCartSection(
                                    quantity = quantity,
                                    onQuantityChange = { quantity = it },
                                    isLoading = cartUiState.addToCartState is UiState.Loading,
                                    onAddToCartClick = {
                                        cartViewModel.addToCart(product.id, quantity) {
                                            onSuccessAddToCart()
                                        }
                                    }
                                )
                            }
                            1 -> {
                                when(reviewsState) {
                                    is UiState.Loading -> {
                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            CircularProgressIndicator()
                                        }
                                    }
                                    is UiState.Error -> {
                                        val message = (reviewsState as UiState.Error).throwable.message ?: "حدث خطأ"
                                        Text(
                                            text = message,
                                            color = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                    is UiState.Success -> {
                                        ProductReviewsSection(
                                            reviews = reviews,
                                            showAddReviewButton = canReview,
                                            onAddReviewClick = { isAddReviewSheetOpen = true }
                                        )
                                    }
                                    else -> {}
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if(isAddReviewSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isAddReviewSheetOpen = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            AddReviewSection(
                onSendReview = { rating, comment ->
                    reviewViewModel.addReview(product.slug, rating, comment)
                    isAddReviewSheetOpen = false
                },
                addReviewState = addReviewState,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen2(
    product: Product,
    onBackClick: () -> Unit,
    onFavoriteClick: (Product) -> Unit,
    onSuccessAddToCart: () -> Unit,
    cartViewModel: CartViewModel = hiltViewModel(),
    reviewViewModel: ReviewViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel(),
    ordersViewModel: OrdersViewModel = hiltViewModel()
) {
    val cartUiState by cartViewModel.uiState.collectAsState()
    val reviewUiState by reviewViewModel.uiState.collectAsState()
    val profileUiState by profileViewModel.profileUiState.collectAsState()
    val ordersState by ordersViewModel.uiState.collectAsState()

    val reviewsState = reviewUiState.reviewsState
    val addReviewState = reviewUiState.addReviewState

    val currentUser = when(profileUiState) {
        is UiState.Success -> (profileUiState as UiState.Success<User>).data.username
        else -> null
    }

    val reviews = when(reviewsState) {
        is UiState.Success -> (reviewsState as UiState.Success<List<Review>>).data
        else -> emptyList()
    }

    val hasReviewed = currentUser?.let { username ->
        reviews.any { it.user == username }
    } ?: false

    val purchasedProducts = ordersState.orders
        .filter { it.status == "Completed" }
        .flatMap { it.items }
        .map { it.product.id }

    val canReview = purchasedProducts.contains(product.id) && !hasReviewed


    val snackbarHostState = remember { SnackbarHostState() }
    var quantity by remember { mutableStateOf(1) }
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Description", "Ratings")
    var isAddReviewSheetOpen by remember { mutableStateOf(false) }

    LaunchedEffect(product.slug) {
        reviewViewModel.getReviews(product.slug)
        ordersViewModel.loadOrders() // جلب الطلبات الحالية للمستخدم
    }

    LaunchedEffect(Unit) {
        cartViewModel.eventFlow.collectLatest { event ->
            if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
        }
        reviewViewModel.eventFlow.collectLatest { event ->
            if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            item {
                ProductImageWithTopBar(
                    product = product,
                    onBackClick = onBackClick,
                    onFavoriteClick = onFavoriteClick
                )
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .offset(y = (-32).dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        ProductInfo(product = product)

                        Spacer(modifier = Modifier.height(16.dp))

                        ProductTabs(
                            tabs = tabs,
                            selectedTabIndex = selectedTabIndex,
                            onTabSelected = { selectedTabIndex = it }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        when(selectedTabIndex) {
                            0 -> {
                                ProductTags(tags = product.tags)
                                Spacer(modifier = Modifier.height(12.dp))
                                ProductDescription(product = product)
                                Spacer(modifier = Modifier.height(24.dp))
                                AddToCartSection(
                                    quantity = quantity,
                                    onQuantityChange = { quantity = it },
                                    isLoading = cartUiState.addToCartState is UiState.Loading,
                                    onAddToCartClick = {
                                        cartViewModel.addToCart(product.id, quantity) {
                                            onSuccessAddToCart()
                                        }
                                    }
                                )
                            }
                            1 -> {
                                when(reviewsState) {
                                    is UiState.Loading -> {
                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            CircularProgressIndicator()
                                        }
                                    }
                                    is UiState.Error -> {
                                        val message = (reviewsState as UiState.Error).throwable.message ?: "حدث خطأ"
                                        Text(
                                            text = message,
                                            color = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                    is UiState.Success -> {
                                        ProductReviewsSection(
                                            reviews = reviews,
                                            showAddReviewButton = !hasReviewed,
                                            onAddReviewClick = { isAddReviewSheetOpen = true }
                                        )
                                    }

                                    else -> {}
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if(isAddReviewSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isAddReviewSheetOpen = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            AddReviewSection(
                onSendReview = { rating, comment ->
                    reviewViewModel.addReview(product.slug, rating, comment)
                    isAddReviewSheetOpen = false
                },
                addReviewState = addReviewState,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}


@Preview(name = "Bottom Nav Light Mode", showBackground = true)
@Composable
fun NewsBottomNavigationPreviewLight() {
    ECommerceTheme(darkTheme = false) {

        val fakeProduct = Product(
            id = "1",
            name = "سماعات بلوتوث",
            slug = "bluetooth-headphones",
            description = "سماعات عالية الجودة بخاصية عزل الضوضاء",
            price = 120.0,
            stock = 10,
            thumbnail = null,
            detailUrl = "",
            category = Category("1", "إلكترونيات"),
            tags = listOf("سماعات", "بلوتوث", "موسيقى"),
            rating = Rating(average = 4.3, count = 12)
        )
        ProductDetailsScreen(product = fakeProduct, onSuccessAddToCart = {}, onBackClick = {}, onFavoriteClick = {})
    }
}

@Preview(name = "Bottom Nav Dark Mode", showBackground = true)
@Composable
fun NewsBottomNavigationPreviewDark() {
    ECommerceTheme(darkTheme = true) {
        val fakeProduct = Product(
            id = "1",
            name = "سماعات بلوتوث",
            slug = "bluetooth-headphones",
            description = "سماعات عالية الجودة بخاصية عزل الضوضاء",
            price = 120.0,
            stock = 10,
            thumbnail = null,
            detailUrl = "",
            category = Category("1", "إلكترونيات"),
            tags = listOf("سماعات", "بلوتوث", "موسيقى"),
            rating = Rating(average = 4.3, count = 12)
        )
        ProductDetailsScreen(product = fakeProduct, onSuccessAddToCart = {}, onBackClick = {}, onFavoriteClick = {})
    }
    }
