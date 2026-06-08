package com.example.worldcupinfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.worldcupinfo.navigation.Screen
import com.example.worldcupinfo.ui.screens.ResultScreen
import com.example.worldcupinfo.ui.screens.SearchScreen
import com.example.worldcupinfo.ui.screens.WelcomeScreen
import com.example.worldcupinfo.ui.theme.WorldCupInfoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WorldCupInfoTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Welcome.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Welcome.route) {
                            WelcomeScreen(
                                onContinue = {
                                    navController.navigate(Screen.Search.route)
                                }
                            )
                        }
                        composable(Screen.Search.route) {
                            SearchScreen(
                                onSearch = { year ->
                                    navController.navigate(Screen.Result.createRoute(year))
                                }
                            )
                        }
                        composable(Screen.Result.route) { backStackEntry ->
                            val year = backStackEntry.arguments?.getString("year") ?: ""
                            ResultScreen(
                                year = year,
                                onGoBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
