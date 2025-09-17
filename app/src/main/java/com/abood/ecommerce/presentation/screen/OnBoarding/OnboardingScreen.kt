package com.abood.ecommerce.presentation.screen.OnBoarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.abood.ecommerce.R
import com.abood.ecommerce.domain.model.OnBoardingData
import com.abood.ecommerce.presentation.navigation.Route
import com.abood.ecommerce.presentation.screen.OnBoarding.compontes.NextBackButton
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    event: (OnBoardingEvent, () -> Unit) -> Unit,
    navController: NavController
) {
    val pages = listOf(
        OnBoardingData(
            R.drawable.splashone,
            "Shop Awesome Products",
            "We have products in different categories including Apparels, Electronics, Accessories, Footwear etc."
        ),
        OnBoardingData(
            R.drawable.splashtwo,
            "Fast Delivery",
            "Your orders will be delivered swiftly and safely."
        ),
        OnBoardingData(
            R.drawable.splashthree,
            "Secure Payment",
            "We offer secure and reliable payment methods."
        )
    )

    val pagerState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->
            AnimatedPagerContent(
                page = page,
                currentPage = pagerState.currentPage,
                pageData = pages[page]
            )
        }

        PagerIndicator(size = pages.size, currentPage = pagerState.currentPage)

        Spacer(modifier = Modifier.height(8.dp))

        NextBackButton(
            currentPage = pagerState.currentPage,
            onNextClick = {
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                }
            },
            onBackClick = {
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                }
            },
            onGetStartClick = {
                event(OnBoardingEvent.SaveAppEntry) {
                    navController.navigate(Route.AppAuthNavigation.route) {
                        popUpTo(Route.OnBoardingScreen.route) { inclusive = true }
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}