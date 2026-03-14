package com.example.rustoretest.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rustoretest.presentation.appdetails.AppDetailsScreen
import com.example.rustoretest.presentation.applist.AppListScreen
import com.example.rustoretest.presentation.theme.RuStoreTestTheme
import com.example.rustoretest.presentation.util.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RuStoreTestTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.AppList.route
                ) {
                    composable(Screen.AppList.route) {
                        AppListScreen(
                            navController = navController
                        )
                    }

                    composable(
                        route = "${Screen.AppDetail.route}/{id}",
                        arguments = listOf(
                            navArgument("id") {
                                type = NavType.StringType
                            }
                        )
                    ) {
                        AppDetailsScreen(
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}
