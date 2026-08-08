package com.alizadeturkan.dashly.core.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.alizadeturkan.dashly.presentation.allApp.AllApp
import com.alizadeturkan.dashly.presentation.auth.login.LoginRoute
import com.alizadeturkan.dashly.presentation.auth.register.RegisterRoute
import com.alizadeturkan.dashly.presentation.cart.CartRoute
import com.alizadeturkan.dashly.presentation.catalog.CategoryScreen
import com.alizadeturkan.dashly.presentation.menu.MenuRoute
import com.alizadeturkan.dashly.presentation.profile.ProfileRoute
import com.alizadeturkan.dashly.presentation.restaurants.RestaurantRoute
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
            LoginRoute(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register){
                        popUpTo(Screen.Login){
                            inclusive = true
                        }
                    }
                },
                onLoginSuccess = {
                    navController.navigate(Screen.Welcome) {
                        popUpTo(Screen.Login) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<Screen.Register> {
            RegisterRoute(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login){
                        popUpTo(Screen.Register){
                            inclusive = true
                        }
                    }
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

        }

        composable<Screen.AllRestaurants> {
            RestaurantRoute(
                onRestaurantClick = {selectedRestaurant->
                    val restaurantId = selectedRestaurant.id
                    navController.navigate(Screen.Menu(restaurantId))
                }
            )
        }

        composable<Screen.Menu> {
            MenuRoute(
                {}
            )
        }

        composable<Screen.Cart> {
            CartRoute(
                onCloseClick = {
                    navController.navigateUp()
                }
            )
        }
//
//        composable<Screen.Profile> {
//            ProfileRoute(
//                onNavigateToLogin = {
//                    navController.navigate(Screen.Login)
//                }
//            )
//        }
    }
}