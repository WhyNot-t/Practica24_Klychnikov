package com.example.medicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medicapp.screens.*
import com.example.medicapp.ui.theme.MedicAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MedicAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MedicAppNav()
                }
            }
        }
    }
}

@Composable
fun MedicAppNav() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        // Онбординг
        composable("splash") {
            SplashScreen(navController)
        }
        composable("onboarding") {
            OnboardingScreen(navController)
        }
        composable("onboarding2") {
            Onboarding2Screen(navController)
        }
        composable("onboarding3") {
            Onboarding3Screen(navController)
        }

        // Новые экраны для ПЗ-24
        composable("login") {
            LoginScreen(navController)
        }
        composable("create_card") {
            CreateCardScreen(navController)
        }
        composable("email_code") {
            EmailCodeScreen(navController)
        }
        composable("create_password") {
            CreatePasswordScreen(navController)
        }

        // Главный экран с Bottom Navigation
        composable("main") {
            MainScreen(navController)
        }
    }
}