package com.abood.ecommerce.presentation.navigation

import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.abood.ecommerce.R
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.presentation.navigation.components.BottomNavigationItem
import com.abood.ecommerce.presentation.navigation.components.NewsBottomNavigation
import com.abood.ecommerce.presentation.screen.ecommerce.cart.CartScreen
import com.abood.ecommerce.presentation.screen.ecommerce.details.ProductDetailsScreen
import com.abood.ecommerce.presentation.screen.ecommerce.home.HomeScreen
import com.abood.ecommerce.presentation.screen.ecommerce.payment.PaymentScreen
import com.abood.ecommerce.presentation.screen.ecommerce.profile.ProfileScreen
import com.abood.ecommerce.presentation.screen.ecommerce.request.OrdersScreen
import com.abood.ecommerce.presentation.screen.ecommerce.search.ProductSearchScreen
import com.google.gson.Gson

import kotlin.String


@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@SuppressLint("RememberReturnType")
@Composable
fun StartAppNavigator(rootNavController: NavController) {

    val bottomNavigationItems = remember {
        listOf(
            BottomNavigationItem(icon = R.drawable.home, text = "Home"),
            BottomNavigationItem(icon = R.drawable.search, text = "Search"),
            BottomNavigationItem(icon = R.drawable.search, text = "cart"),
            BottomNavigationItem(icon = R.drawable.home, text = "Request"),
            BottomNavigationItem(icon = R.drawable.search, text = "Account"),
        )
    }

    val navController = rememberNavController()
    val backstackState = navController.currentBackStackEntryAsState().value
    var selectedItem by rememberSaveable {
        mutableStateOf(0)
    }

    selectedItem = remember(key1 = backstackState) {
        when {
            backstackState?.destination?.route?.startsWith(Route.Home.route) == true -> 0
            backstackState?.destination?.route?.startsWith(Route.Search.route) == true -> 1
            backstackState?.destination?.route?.startsWith(Route.Cart.route) == true -> 2
            backstackState?.destination?.route?.startsWith(Route.Requests.route) == true -> 3
            backstackState?.destination?.route?.startsWith(Route.Account.route) == true -> 4
            else -> 0
        }
    }

    val isBottomBarVisible = remember(key1 = backstackState) {
        backstackState?.destination?.route?.startsWith(Route.Home.route) == true ||
                backstackState?.destination?.route?.startsWith(Route.Search.route) == true ||
                backstackState?.destination?.route?.startsWith(Route.Cart.route) == true ||
                backstackState?.destination?.route?.startsWith(Route.Requests.route) == true ||
                backstackState?.destination?.route?.startsWith(Route.Account.route) == true
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {

            if (isBottomBarVisible) {
                NewsBottomNavigation(
                    items = bottomNavigationItems,
                    selected = selectedItem,
                    onItemClick = { index ->
                        when (index) {
                            0 -> navigationToTop(
                                navController = navController,
                                route = Route.Home.route
                            )

                            1 -> navigationToTop(
                                navController = navController,
                                route = Route.Search.route
                            )

                            2 -> navigationToTop(
                                navController = navController,
                                route = Route.Cart.route
                            )

                            3 -> navigationToTop(
                                navController = navController,
                                route = Route.Requests.route
                            )

                            4 -> navigationToTop(
                                navController = navController,
                                route = Route.Account.route
                            )
                        }
                    })
            }
        }
    )
    {
        NavHost(
            navController = navController,
            startDestination = Route.Home.route,
            modifier = Modifier
                .padding(
                    top = it.calculateTopPadding(),
                    bottom = it.calculateBottomPadding()
                )

        ) {

            composable(route = Route.Home.route) {
                HomeScreen(
                    onCategoryClick = { cat ->
                        navController.navigate(
                            Route.CategoryProducts.createRoute(
                                cat.slug,
                                cat.name
                            )
                        )
                    },
                    onProductClick = {pro->
                        navController.navigate(Route.ProductDetails.createRoute(pro))
                    },
                    seeAllClick = {}
                )
            }
            composable(route = Route.Search.route) {
                ProductSearchScreen(onProductClick = {pro->
                    navController.navigate(Route.ProductDetails.createRoute(pro))

                })
            }


            composable(route = Route.Cart.route) {
                CartScreen()
            }


            composable(route = Route.Requests.route) {
                OrdersScreen(navController)
            }

            composable(
                route = Route.Payment.route,
                arguments = listOf(navArgument("orderId") { type = NavType.StringType })
            ) { backStackEntry ->
                val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
                PaymentScreen(orderId = orderId)
            }



            composable(route = Route.Account.route) {
                ProfileScreen {
                    rootNavController.navigate(Route.AppAuthNavigation.route) {
                        popUpTo(0)
                    }
                }

            }

            composable(
                route = Route.CategoryProducts.route,
                arguments = listOf(
                    navArgument("slug") { type = NavType.StringType },
                    navArgument("name") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val slug = backStackEntry.arguments?.getString("slug") ?: ""
                val name = backStackEntry.arguments?.getString("name") ?: ""
//                CategoryProductsScreen(
//                    slug = slug,
//                    name = name,
//                    onProductClick = { product ->
//                        Log.d("TAG", "Product clicked: ${product.name}")
//                    },
//                    onBackClick = {
//                        navController.popBackStack()
//                    }
//                )
            }

            composable(
                route = Route.ProductDetails.route,
                arguments = listOf(navArgument("productJson") { type = NavType.StringType })
            ) { navBackStackEntry ->
                val productJson = navBackStackEntry.arguments?.getString("productJson")
                val product = Gson().fromJson(productJson, Product::class.java)

                if (product != null) {
                    ProductDetailsScreen(
                        product = product,
                        onBackClick = { navController.popBackStack() },
                        onFavoriteClick = { p -> /* Handle favorite */ },
                        onSuccessAddToCart = {
                            navController.navigate(Route.Home.route)
                        }
                    )
                } else {
                    // حالة خطأ: المنتج غير موجود
                    Text("Product not found")
                }
            }


        }
    }
}


fun navigationToTop(navController: NavController, route: String) {
    navController.navigate(route) {
        popUpTo(navController.graph.startDestinationId) { inclusive = false }
        launchSingleTop = true
        restoreState = true
    }
}


@Composable
fun PlaceholderScreen(
    modifier: Modifier = Modifier,
    text: String,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}