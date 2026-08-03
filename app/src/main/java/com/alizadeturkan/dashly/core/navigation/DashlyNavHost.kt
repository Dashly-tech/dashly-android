package com.alizadeturkan.dashly.core.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.alizadeturkan.dashly.presentation.allApp.AllApp
import com.alizadeturkan.dashly.presentation.auth.login.LoginScreen
import com.alizadeturkan.dashly.presentation.auth.register.RegisterRoute
import com.alizadeturkan.dashly.presentation.catalog.CategoryScreen
import com.alizadeturkan.dashly.presentation.welcome.WelcomeScreen

@Composable
fun DashlyNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome,
        modifier = modifier
    ) {
        composable<Screen.Welcome> {
            WelcomeScreen(
                onViewFullAppClick = {
                    navController.navigate(Screen.AllApp)
                },
                onBrowseDishesClick = {
                    navController.navigate(Screen.DishesCatalog)
                }
            )
        }

        composable<Screen.Login> {
            LoginScreen(
                email = "",
                password = "",
                onLoginSuccess = {
                    navController.navigate(Screen.Welcome) {
                        popUpTo(Screen.Login) {
                            inclusive = true
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register)
                },
                onEmailChange = {},
                onPasswordChange = {},
            )
        }

        composable<Screen.Register> {
            RegisterRoute(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login)
                },
                onRegisterSuccess = {
                    navController.navigate(Screen.Welcome) {
                        popUpTo(Screen.Register) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<Screen.AllApp> {
            AllApp()
        }

        composable<Screen.DishesCatalog> {
            CategoryScreen(
                {},
            )
        }

        composable<Screen.AllRestaurants> {
        }


    }
}