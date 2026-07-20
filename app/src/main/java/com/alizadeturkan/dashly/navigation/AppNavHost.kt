package com.alizadeturkan.dashly.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.alizadeturkan.dashly.presentation.auth.navigation.AuthGraph
import com.alizadeturkan.dashly.presentation.auth.navigation.authGraph

@Composable
fun AppNavHost(
    isUserLoggedIn: Boolean = false,
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController,
        startDestination = if (isUserLoggedIn) "welcome" else AuthGraph,
    ){
        authGraph(
            navController = navController,
            onAuthSuccess = {
                navController.navigate("home") {
                    popUpTo(AuthGraph){inclusive = true}
                }
            }
        )
    }
}