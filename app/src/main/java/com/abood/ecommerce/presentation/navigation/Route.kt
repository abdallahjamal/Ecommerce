package com.abood.ecommerce.presentation.navigation

import android.net.Uri
import com.abood.ecommerce.domain.model.product.Product
import com.google.gson.Gson

sealed class Route(val route : String){

    object AppOnBoardingNavigation : Route(route = "appOnBoardingNavigation")
    object AppAuthNavigation : Route(route = "appAuthNavigation")
    object AppStartNavigation : Route(route = "AppStartNavigation")


    object OnBoardingScreen : Route(route = "onBoardingScreen")

    object Login : Route("login")
    object SignUp : Route("signup")
    object EmailVerification : Route("email_verification/{email}") {
        fun createRoute(email: String) = "email_verification/${email}"
    }

    object Home : Route("home")
    object Categories : Route("categories")
    object Cart : Route("cart")
    object Requests : Route("requests")
    object Account : Route("account")
    object Search : Route("search")



    object CategoryProducts : Route("category_products/{slug}/{name}") {
        fun createRoute(slug: String, name: String): String {
            return "category_products/$slug/$name"
        }
    }


    object ProductDetails : Route("product_details/{productJson}") {
        fun createRoute(product: Product): String {

            val productJson = Uri.encode(Gson().toJson(product))
            return "product_details/$productJson"
        }
    }

    object Payment : Route("payment/{orderId}") {
        fun createRoute(orderId: String) = "payment/$orderId"
    }



}