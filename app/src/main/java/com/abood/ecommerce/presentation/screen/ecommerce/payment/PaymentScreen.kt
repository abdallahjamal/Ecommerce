package com.abood.ecommerce.presentation.screen.ecommerce.payment

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.ecommerce.presentation.viewmodel.ecommerce.payment.PaymentViewModel
import androidx.core.net.toUri

@Composable
fun PaymentScreen(
    orderId: String,
    paymentViewModel: PaymentViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val paymentUrl by paymentViewModel.paymentUrl.collectAsState()
    val isLoading by paymentViewModel.isLoading.collectAsState()
    val error by paymentViewModel.error.collectAsState()

    var hasOpened by remember { mutableStateOf(false) }

    LaunchedEffect(orderId) {
        paymentViewModel.startPayment(orderId)
    }

//    // افتح المتصفح فقط مرة واحدة بعد وصول الرابط
//    paymentUrl?.let { url ->
//        if (!hasOpened) {
//            LaunchedEffect(url) {
//                hasOpened = true
//                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
//                context.startActivity(intent)
//            }
//        }
//    }

    paymentUrl?.let { url ->
        if (!hasOpened) {
            LaunchedEffect(url) {
                hasOpened = true
                val intent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
                    addCategory(Intent.CATEGORY_BROWSABLE)
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
                }
                val chooser = Intent.createChooser(intent, "افتح باستخدام المتصفح")
                context.startActivity(chooser)
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            isLoading -> CircularProgressIndicator()
            error != null -> Text(text = error ?: "حدث خطأ", color = Color.Red)
            paymentUrl == null -> Text(text = "جاري التحضير للدفع…")
        }
    }
}
