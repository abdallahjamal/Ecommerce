package com.abood.ecommerce.presentation.screen.ecommerce.cart


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

import com.abood.ecommerce.domain.model.cart.CartSummary
import com.abood.ecommerce.domain.model.coupon.Coupon
import com.abood.ecommerce.presentation.common.CartUiState
import com.abood.ecommerce.presentation.common.HandleResultUI
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.viewmodel.ecommerce.cart.CartViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.coupon.CouponUiState
import com.abood.ecommerce.presentation.viewmodel.ecommerce.coupon.CouponViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.order.OrdersViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.collections.isNotEmpty


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartViewModel: CartViewModel = hiltViewModel(),
    couponViewModel: CouponViewModel = hiltViewModel(),
    ordersViewModel: OrdersViewModel = hiltViewModel(),
) {
    val cartUiState by cartViewModel.uiState.collectAsState()
    val ordersUiState by ordersViewModel.uiState.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    var showCouponSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        launch {
            cartViewModel.eventFlow.collectLatest { event ->
                if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
            }
        }
        launch {
            couponViewModel.eventFlow.collectLatest { event ->
                if (event is UiEvent.ShowSnackbar) snackbarHostState.showSnackbar(event.message)
            }
        }
        launch {
            ordersViewModel.uiState.collectLatest { state ->
                if (state.error != null) {
                    snackbarHostState.showSnackbar(state.error)
                } else if (state.selectedOrder != null) {
                    snackbarHostState.showSnackbar("تم إنشاء الطلب بنجاح ✅")
                    cartViewModel.fetchCart()
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            val cart = (cartUiState.cartState as? UiState.Success)?.data
            val items = cart?.items ?: emptyList()
            if (items.isNotEmpty()) {

                OrderSummarySection(
                    summary = CartSummary(
                        subtotal = cart!!.totalPrice.withoutDiscount,
                        shipping = 0.0,
                        total = cart.totalPrice.withDiscount,
                        itemCount = items.sumOf { it.quantity }
                    ),
                    onCheckout = {
                        ordersViewModel.createOrder()
                    }
                )

            }
        }
    ) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SimpleCartToolbar(
                onCouponClick = { showCouponSheet = true },
            )

            HandleResultUI(
                state = cartUiState.cartState,
                loadingContent = { FullScreenLoader() },
                errorContent = { FullScreenError(it) },
                successContent = { cart ->
                    if (cart.items.isEmpty()) {
                        FullScreenEmpty("Cart Empty")
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(cart.items, key = { it.product.id }) { item ->
                                CartItemCard(
                                    item = item,
                                    onRemoveItem = { id ->
                                        cartViewModel.removeFromCart(id)
                                    }
                                )
                            }
                        }
                    }
                }
            )





        }
    }

    if (showCouponSheet) {
        CouponBottomSheet(
            couponUiState = cartUiState.applyCouponState,
            onDismiss = { showCouponSheet = false },
            onApply = { code ->
                cartViewModel.applyCoupon(code)
                showCouponSheet = false
            }
        )
    }


}


@Composable
fun FullScreenLoader() = Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    CircularProgressIndicator()
}

@Composable
fun FullScreenError(throwable: Throwable) =
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(throwable.message ?: "حدث خطأ", textAlign = TextAlign.Center)
    }

@Composable
fun FullScreenEmpty(message: String) =
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(message, textAlign = TextAlign.Center)
    }
