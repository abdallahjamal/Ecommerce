package com.abood.ecommerce.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.abood.ecommerce.presentation.screen.OnBoarding.OnboardingScreen
import com.abood.ecommerce.presentation.screen.auth.EmailVerificationScreen
import com.abood.ecommerce.presentation.screen.auth.Login.LoginScreen
import com.abood.ecommerce.presentation.screen.auth.SignUp.SignUpScreen
import com.abood.ecommerce.presentation.viewmodel.OnBoarding.OnBoardingViewModel



@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun AppNavGraph(
    startNavigation: String,
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startNavigation
    ) {

        navigation(
            route = Route.AppOnBoardingNavigation.route,
            startDestination = Route.OnBoardingScreen.route
        ) {
            composable(route = Route.OnBoardingScreen.route) {
                val viewModel: OnBoardingViewModel = hiltViewModel()
                OnboardingScreen(viewModel::onEvent, navController = navController)
            }
        }

        navigation(
            route = Route.AppAuthNavigation.route,
            startDestination = Route.Login.route
        ) {
            composable(route = Route.Login.route) {
                LoginScreen(
                    onSuccessLogin = {
                        navController.navigate(Route.AppStartNavigation.route) {
                            popUpTo(0)
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Route.SignUp.route) {
                            popUpTo(0)
                        }
                    }
                )
            }

            composable(route = Route.SignUp.route) {
                SignUpScreen(
                    onSignUpSuccess = { email ->
                        navController.navigate(Route.EmailVerification.createRoute(email)) {
                            popUpTo(0)
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(Route.Login.route) {
                            popUpTo(0)
                        }
                    }
                )
            }

            composable(
                route = Route.EmailVerification.route,
                arguments = listOf(navArgument("email") { type = NavType.StringType })
            ) { backStackEntry ->
                val email = backStackEntry.arguments?.getString("email")

                if (email != null) {
                    EmailVerificationScreen(
                        emailAddress = email,
                        onNavigateToLogin = { navController.navigate(Route.Login.route) }
                    )
                }
            }
        }


        navigation(
            route = Route.AppStartNavigation.route,
            startDestination = Route.Home.route
        ) {
            composable(route = Route.Home.route) {
                StartAppNavigator(navController)
            }
        }

 }
}