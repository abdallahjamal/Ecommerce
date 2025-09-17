package com.abood.ecommerce.presentation.screen.ecommerce.request

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.order.OrdersViewModel


import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.navigation.NavController
import com.abood.ecommerce.domain.model.order.Order
import com.abood.ecommerce.presentation.navigation.Route


@Composable
fun OrdersScreen(
    navController: NavController,
    ordersViewModel: OrdersViewModel = hiltViewModel()
) {
    val uiState by ordersViewModel.uiState.collectAsState()

    val tabs = listOf("Pending", "Completed")
    var selectedTabIndex by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Tab Bar
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(text = title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            uiState.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { Text(text = uiState.error ?: "حدث خطأ", color = Color.Red) }
            }
            else -> {
                val ordersToShow = if (selectedTabIndex == 0) {
                    uiState.orders.filter { it.status.equals("Pending", ignoreCase = true) }
                } else {
                    uiState.orders.filter { it.status.equals("Completed", ignoreCase = true) }
                }

                if (ordersToShow.isEmpty()) {
                    EmptyOrdersScreen()
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(ordersToShow) { order ->
                            OrderItemCard(order = order, navController = navController)
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun OrderItemCard(
    order: Order,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
           ,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Order ID: ${order.orderId}",
                fontWeight = FontWeight.Bold
            )
            Text(text = "Date: ${order.orderDate}")
            Text(text = "Total: $${order.totalPrice}")
            Text(text = "Status: ${order.status}")
            Spacer(modifier = Modifier.height(8.dp))

            // عرض المنتجات داخل الطلب
            order.items.forEach { item ->
                Text(text = "${item.quantity}x ${item.product.name} - $${item.price}")
            }

            if (order.status.equals("Pending", ignoreCase = true)) {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        navController.navigate(Route.Payment.createRoute(order.orderId))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "إكمال عملية الشراء")
                }
            }

        }
}}



@Composable
fun EmptyOrdersScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.List,
            contentDescription = "Empty orders list",
            modifier = Modifier.size(120.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "لا توجد طلبات",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "يمكنك إضافة طلب عبر إتمام عملية الشراء من سلة المشتريات",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
    }
}
