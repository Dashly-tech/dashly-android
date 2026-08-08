package com.alizadeturkan.dashly.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alizadeturkan.dashly.core.components.TopBar
import com.alizadeturkan.dashly.core.navigation.DashlyNavHost
import com.alizadeturkan.dashly.core.navigation.Screen
import com.alizadeturkan.dashly.presentation.cart.CartRoute
import com.alizadeturkan.dashly.presentation.drawer.DashlyDrawerContent
import kotlinx.coroutines.launch

@Composable
fun MainAppScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isCartScreen = currentDestination?.hasRoute<Screen.Cart>() == true

    fun navigateAndClose(action: () -> Unit) {
        scope.launch { drawerState.close() }
        action()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DashlyDrawerContent(
                onCloseClick = { scope.launch { drawerState.close() } },
                onHomeClick = {
                    navigateAndClose {
                        navController.navigate(Screen.Welcome) {
                            popUpTo(Screen.Welcome) { inclusive = true }
                        }
                    }
                },
                onLatestDishesClick = {
                    navigateAndClose { navController.navigate(Screen.AllApp) }
                },
                onDiscountedDishesClick = {
                    navigateAndClose { navController.navigate(Screen.AllApp) }
                },
                onPopularRestaurantsClick = {
                    navigateAndClose { navController.navigate(Screen.AllApp) }
                },
                onPopularDishesClick = {
                    navigateAndClose { navController.navigate(Screen.AllApp) }
                },
                onDishesCatalogClick = {
                    navigateAndClose { navController.navigate(Screen.DishesCatalog) }
                },
                onAllRestaurantsClick = {
                    navigateAndClose { navController.navigate(Screen.AllRestaurants) }
                }
            )
        }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                if (!isCartScreen) {
                    TopBar(
                        isLoggedIn = isLoggedIn,
                        onMenuClick = {
                            scope.launch { drawerState.open() }
                        },
                        onLogoClick = {
                            navController.navigate(Screen.Welcome) {
                                popUpTo(Screen.Welcome) { inclusive = true }
                            }
                        },
                        onLoginClick = {
                            navController.navigate(Screen.Login)
                        },
                        onRegisterClick = {
                            navController.navigate(Screen.Register)
                        },
                        onProfileClick = {
                            // Profile nav
                        },
                        onLogoutClick = {
                            viewModel.logout()
                            navController.navigate(Screen.Welcome) {
                                popUpTo(0) { inclusive = true }
                            }
                        },
                        onCartClick = {
                            navController.navigate(Screen.Cart)
                        }
                    )
                }
            }
        ) { innerPadding ->
            DashlyNavHost(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}