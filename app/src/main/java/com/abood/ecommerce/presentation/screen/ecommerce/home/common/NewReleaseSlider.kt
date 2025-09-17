package com.abood.ecommerce.presentation.screen.ecommerce.home.common


import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.abood.ecommerce.R
import kotlinx.coroutines.delay







@Composable
fun NewReleaseSlider() {

    val items = listOf(
        NewSliderContent(R.drawable.splashone, "New Release", "Nike Air Max Plus", "Shop Now"),
        NewSliderContent(R.drawable.splashtwo, "Limited Edition", "Adidas Ultraboost 22", "Explore"),
        NewSliderContent(R.drawable.splashthree, "Exclusive Offer", "Puma RS-X Bold", "Explore")
    )



    val pagerState = rememberPagerState(initialPage = 0, pageCount = { items.size })
    val isBeingDragged by pagerState.interactionSource.collectIsDraggedAsState()


    LaunchedEffect(key1 = pagerState, key2 = isBeingDragged) {
        while (true) {
            if (!isBeingDragged) {
                delay(5000L)
                val nextPage = (pagerState.currentPage + 1) % items.size
                pagerState.animateScrollToPage(nextPage)
            } else {
                delay(300L)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 16.dp
        ) { page ->
            ImprovedNewReleaseCard(item = items[page], pagerState = pagerState, page = page)
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(items.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (isSelected) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray)
                )
            }
        }
    }
}


