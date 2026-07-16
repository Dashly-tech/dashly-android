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
import com.alizadeturkan.dashly.presentation.components.TopBar
import com.alizadeturkan.dashly.presentation.login.LoginScreen
import com.alizadeturkan.dashly.presentation.register.RegisterScreen
import com.alizadeturkan.dashly.ui.theme.DashlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashlyTheme {
                var emailState by remember { mutableStateOf("") }
                var nameState by remember { mutableStateOf("") }
                var passwordState by remember { mutableStateOf("") }
                var isLoginScreen by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopBar(
                            {},
                            {},
                            {},
                            {},
                            {}
                        )
                    }
                ) { innerPadding ->
                    if (isLoginScreen) {
                        LoginScreen(
                            email = emailState,
                            password = passwordState,
                            onEmailChange = { emailState = it },
                            onPasswordChange = { passwordState = it },
                            onLoginClick = { /* Login logic */ },
                            onRegisterClick = { isLoginScreen = false },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        RegisterScreen(
                            name = nameState,
                            email = emailState,
                            password = passwordState,
                            onNameChange = { nameState = it },
                            onEmailChange = { emailState = it },
                            onPasswordChange = { passwordState = it },
                            onLoginClick = { isLoginScreen = true },
                            onRegisterClick = { /* Register logic */ },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}



