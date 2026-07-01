package com.example.medicapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.medicapp.navigation.BottomNavItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    var selectedItem by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val items = listOf(
                    BottomNavItem.Tests,
                    BottomNavItem.News,
                    BottomNavItem.Cart,
                    BottomNavItem.Profile
                )
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = when(index) {
                                    0 -> Icons.Default.Home
                                    1 -> Icons.Default.Info
                                    2 -> Icons.Default.ShoppingCart
                                    else -> Icons.Default.Person
                                },
                                contentDescription = item.label
                            )
                        },
                        label = { Text(item.label) },
                        selected = selectedItem == index,
                        onClick = {
                            selectedItem = index
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "tests",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("tests") { TestsScreen(navController) }
            composable("news") { NewsScreen() }
            composable("cart") { CartScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}