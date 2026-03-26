package com.developer.androidcomposeplayground.jetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute


@Composable
fun NavGraph(){
    //navController ->handle navigation
    //rememberNavController ->create & remember the navController
    val navController = rememberNavController()

    NavHost(navController=navController, startDestination = MyNavRoutes.LoginScreen){
        composable<MyNavRoutes.LoginScreen>{
            LoginScreenUI(navController)
        }

        composable<MyNavRoutes.HomeScreen>{
            HomeScreenUi(navController)
        }

        //backstackEntry is a lambda function having data and arguments which are passed during arguments
        composable<MyNavRoutes.WelcomeScreen> { backStackEntry ->
            val data = backStackEntry.toRoute<MyNavRoutes.WelcomeScreen>()
            WelcomeScreenUI(data.username,navController)
        }
    }
}
