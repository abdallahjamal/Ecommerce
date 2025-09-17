package com.abood.ecommerce.presentation.screen.ecommerce.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.abood.ecommerce.domain.model.coupon.Coupon
import com.abood.ecommerce.presentation.common.HandleResultUI
import com.abood.ecommerce.presentation.common.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CouponBottomSheet(
    couponUiState: UiState<Coupon>,
    onDismiss: () -> Unit,
    onApply: (String) -> Unit
) {
    var couponText by remember { mutableStateOf("") }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Enter Code Coupon", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = couponText,
                onValueChange = { couponText = it },
                label = { Text("Code Coupon") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { onApply(couponText) },
                modifier = Modifier.fillMaxWidth()
            ) {
                if (couponUiState is UiState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Apply")
                }
            }

            Spacer(Modifier.height(12.dp))
            HandleResultUI(
                state = couponUiState,
                loadingContent = {},
                errorContent = { it.message?.let { text -> Text(text, color = MaterialTheme.colorScheme.error) } },
                successContent = { coupon -> Text("Done Discount : ${coupon.discount}") }
            )
        }
    }
}

