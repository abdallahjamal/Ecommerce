package com.abood.ecommerce.presentation.screen.ecommerce.request

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape


//
//@Composable
//fun OrdersScreen() {
//
//
//    val tabs = listOf("On hold", "Complete")
//    var selectedTabIndex by remember { mutableStateOf(0) }
//
//    // بيانات وهمية للعرض
//    val pendingOrders = emptyList<Order>() // يمكنك وضع قائمة هنا
//    val completedOrders = listOf(
//        Order("dcc 1", "2025-07-30", "Complete", 28.75)
//    )
//    Column(modifier = Modifier.fillMaxSize()) {
//
//        // Tab Bar
//        TabRow(selectedTabIndex = selectedTabIndex) {
//            tabs.forEachIndexed { index, title ->
//                Tab(
//                    selected = selectedTabIndex == index,
//                    onClick = { selectedTabIndex = index },
//                    text = { Text(text = title) }
//                )
//            }
//        }
//
//        // Display content based on selected tab
//        when (selectedTabIndex) {
//            0 -> OrdersContent(orders = pendingOrders)
//            1 -> OrdersContent(orders = completedOrders)
//        }
//    }
//}
//
//@Composable
//fun OrdersContent(orders: List<Order>) {
//    // Check if the list of orders is empty
//    if (orders.isEmpty()) {
//        EmptyOrdersScreen()
//    } else {
//        // Display the list of orders using LazyColumn
//        LazyColumn(
//            modifier = Modifier.fillMaxSize(),
//            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
//            verticalArrangement = Arrangement.spacedBy(8.dp)
//        ) {
//            items(orders) { order ->
//                OrderItemCard(order = order)
//            }
//        }
//    }
//}
//
//@Composable
//fun EmptyOrdersScreen2() {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Image(
//            imageVector = Icons.Default.List, // يمكنك استبدال هذا برسم توضيحي أفضل
//            contentDescription = "Empty orders list",
//            modifier = Modifier.size(120.dp),
//            // يمكنك إضافة tint للون
//        )
//        Spacer(modifier = Modifier.height(16.dp))
//        Text(
//            text = "قائمة الطلبات فارغة",
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold
//        )
//        Spacer(modifier = Modifier.height(8.dp))
//        Text(
//            text = "يمكنك إضافة الطلب عبر إتمام عملية الشراء من سلة المشتريات",
//            style = MaterialTheme.typography.bodySmall,
//            color = Color.Gray
//        )
//        Spacer(modifier = Modifier.height(24.dp))
//        Button(
//            onClick = { /* Handle navigation to products screen */ },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text(text = "تصفح المنتجات")
//        }
//    }
//}
//
//@Composable
//fun OrderItemCard2(order: Order) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .clip(RoundedCornerShape(8.dp)),
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            // Status Tag (e.g., "مكتمل")
//            Text(
//                text = order.status,
//                color = Color.White,
//                modifier = Modifier
//                    .background(Color.Green)
//                    .padding(horizontal = 8.dp, vertical = 4.dp)
//                    .clip(RoundedCornerShape(4.dp))
//            )
//
//            Spacer(modifier = Modifier.width(16.dp))
//
//            // Order Details
//            Column(
//                modifier = Modifier.weight(1f)
//            ) {
//                Text(
//                    text = "طلب (${order.id})",
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.SemiBold
//                )
//                Spacer(modifier = Modifier.height(4.dp))
//                Text(
//                    text = order.date,
//                    fontSize = 12.sp,
//                    color = Color.Gray
//                )
//            }
//
//            // Price and Icon
//            Column(horizontalAlignment = Alignment.End) {
//                Text(
//                    text = "$${order.price}",
//                    fontSize = 14.sp,
//                    fontWeight = FontWeight.Bold
//                )
//                Icon(
//                    imageVector = Icons.Default.List, // يمكنك استبدال هذا برمز أفضل
//                    contentDescription = "Order details",
//                    modifier = Modifier.size(24.dp)
//                )
//            }
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun OrdersScreenPreview() {
//    MaterialTheme {
//        OrdersScreen()
//    }
//}