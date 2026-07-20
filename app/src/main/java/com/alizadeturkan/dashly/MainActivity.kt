package com.alizadeturkan.dashly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.alizadeturkan.dashly.core.components.TopBar
import com.alizadeturkan.dashly.presentation.auth.login.LoginScreen
import com.alizadeturkan.dashly.core.theme.DashlyTheme
import com.alizadeturkan.dashly.navigation.AppNavHost
import com.alizadeturkan.dashly.presentation.auth.navigation.LoginRoute
import com.alizadeturkan.dashly.presentation.category.CategoryScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashlyTheme {
                val navController = rememberNavController()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopBar(
                            false,
                            {},
                            {},
                            {
                                navController.navigate(LoginRoute){
                                    launchSingleTop = true
                                }
                            },
                            {},
                            {},
                            {
                                navController.navigate(LoginRoute){
                                    launchSingleTop = true
                                }
                            },
                            {}
                        )
                    }
                ) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



