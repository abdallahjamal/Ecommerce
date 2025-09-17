package com.abood.ecommerce.presentation.screen.ecommerce.cart


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.abood.ecommerce.domain.model.cart.CartSummary





@Composable
fun OrderSummarySection(
    summary: CartSummary,
    onCheckout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.secondaryContainer,
                RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            )
            .padding(20.dp)
    ) {
        Text(
            text = "Order Summary",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.End),
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
        Spacer(modifier = Modifier.height(12.dp))
        SummaryRow(label = "Subtotal", value = "$${summary.subtotal}")
        SummaryRow(label = "Shipping", value = "$${summary.shipping}")
        if (summary.discount > 0) {
            SummaryRow(
                label = "Discount",
                value = "-$${summary.discount}",
                isDiscount = true
            )
        }
        Divider(
            modifier = Modifier.padding(vertical = 12.dp),
            color = MaterialTheme.colorScheme.outline
        )
        SummaryRow(label = "Total", value = "$${summary.total}", isTotal = true)
        Spacer(modifier = Modifier.height(16.dp))
        CheckoutButton(
            itemCount = summary.itemCount,
            onCheckout = onCheckout
        )
    }
}


//@Composable
//fun OrderSummarySection1(summary: CartSummary) {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .background(MaterialTheme.colorScheme.surface)
//            .padding(16.dp)
//    ) {
//        Text(
//            text = "Info Order",
//            style = MaterialTheme.typography.titleMedium,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.align(Alignment.End),
//            color = MaterialTheme.colorScheme.onSurface
//        )
//        Spacer(modifier = Modifier.height(16.dp))
//        SummaryRow(label = "Subtotal", value = "$${summary.subtotal}")
//        SummaryRow(label = "Shipping cost", value = "$${summary.shipping}")
//        if (summary.discount > 0) {
//            SummaryRow(label = "Discount", value = "-$${summary.discount}", isDiscount = true)
//        }
//        Divider(modifier = Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outline)
//        SummaryRow(
//            label = "Total",
//            value = "$${summary.total}",
//            isTotal = true
//        )
//        Spacer(modifier = Modifier.height(16.dp))
//        CheckoutButton(itemCount = summary.itemCount)
//    }
//}