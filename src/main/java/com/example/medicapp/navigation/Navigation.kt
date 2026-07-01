package com.example.medicapp.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Onboarding2 : Screen("onboarding2")
    object Onboarding3 : Screen("onboarding3")
    object Login : Screen("login")
    object Main : Screen("main")
    object Tests : Screen("tests")
    object Profile : Screen("profile")
    object News : Screen("news")
    object Cart : Screen("cart")
}

sealed class BottomNavItem(
    val route: String,
    val label: String
) {
    object Tests : BottomNavItem("tests", "Анализы")
    object News : BottomNavItem("news", "Новости")
    object Cart : BottomNavItem("cart", "Корзина")
    object Profile : BottomNavItem("profile", "Профиль")
}