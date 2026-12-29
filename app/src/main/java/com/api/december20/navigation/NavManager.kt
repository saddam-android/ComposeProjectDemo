package com.api.december20.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.presentation.screens.FeedHomeScreen
import com.api.december20.presentation.screens.FeedWelcome
import com.api.december20.presentation.screens.RegistrationScreen
import com.api.december20.presentation.screens.RegistrationWelcomeScreen
import com.google.gson.Gson


@Composable
fun NavManager(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {

    NavHost(navController = navController, startDestination = Routes.RegistrationScreen.rout) {
        composable(route = Routes.FeedHomeScreen.rout) {
            FeedHomeScreen(modifier = modifier, navController = navController)
        }
        composable(route = Routes.FeedWelcomeScreen.rout, arguments = listOf(navArgument("feedJson") { NavType.StringType;nullable = true})){ backStateEntry->
            val json = backStateEntry.arguments?.getString("feedJson")
            val feed = json?.let { Gson().fromJson(it, FeedResponseModel.Result::class.java) }
            FeedWelcome(item = feed,modifier = modifier)

        }
        composable(route = Routes.RegistrationScreen.rout){
            RegistrationScreen(modifier = modifier, navController = navController)
        }
        composable(route = Routes.RegistrationWelcome.rout, arguments = listOf(
            navArgument("name"){ NavType.StringType; nullable = true},
            navArgument("email"){ NavType.StringType; nullable = true},
            navArgument("phone"){ NavType.StringType; nullable = true},
            navArgument("password"){ NavType.StringType; nullable = true},
            )){ backStackEntry->
            val name = backStackEntry.arguments?.getString("name")
            val email = backStackEntry.arguments?.getString("email")
            val phone = backStackEntry.arguments?.getString("phone")
            val password = backStackEntry.arguments?.getString("password")
            RegistrationWelcomeScreen(name = name,email = email,phone = phone,password = password,modifier = modifier,navController=navController)

        }
    }
}