package com.alizadeturkan.dashly.core.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.alizadeturkan.dashly.domain.model.MenuItemUiModel
import com.alizadeturkan.dashly.domain.model.RestaurantUiModel
import com.alizadeturkan.dashly.presentation.allApp.AllApp
import com.alizadeturkan.dashly.presentation.auth.login.LoginRoute
import com.alizadeturkan.dashly.presentation.auth.login.LoginScreen
import com.alizadeturkan.dashly.presentation.auth.register.RegisterRoute
import com.alizadeturkan.dashly.presentation.catalog.CategoryScreen
import com.alizadeturkan.dashly.presentation.menu.MenuScreen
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
                        popUpTo(Screen.Register){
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
                        popUpTo(Screen.Login){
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
            CategoryScreen(
                {},
            )
        }

        composable<Screen.AllRestaurants> {
        }

        composable<Screen.Menu> {
//            val sampleRestaurant = RestaurantUiModel(
//                id = "1",
//                name = "Milli Restoran",
//                type = "Azərbaycan",
//                location = "Bakı, Nərimanov r.",
//                phoneNumber = "+994501234567",
//                imageUrl = "https://picsum.photos/600/400"
//            )
//
//            val sampleMenuItems = listOf(
//                MenuItemUiModel(
//                    id = "m1",
//                    title = "Margherita Pizza",
//                    restaurantName = "Milli Restoran",
//                    location = "Bakı, Nərimanov r.",
//                    price = "$12.99",
//                    imageUrl = "https://picsum.photos/600/400"
//                ),
//                MenuItemUiModel(
//                    id = "m2",
//                    title = "Pepperoni Pizza",
//                    restaurantName = "Milli Restoran",
//                    location = "Bakı, Nərimanov r.",
//                    price = "$14.99",
//                    imageUrl = "https://picsum.photos/600/400"
//                )
//            )

//            MenuScreen(
//                restaurant = sampleRestaurant,
//                menuItems = sampleMenuItems,
//                onAddToCartClick = {}
//            )
        }


    }
}