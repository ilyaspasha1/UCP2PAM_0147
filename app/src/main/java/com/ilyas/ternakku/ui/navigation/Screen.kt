package com.ilyas.ternakku.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    
    object Detail : Screen("detail/{id}") {
        fun createRoute(id: Int) = "detail/$id"
    }
    
    object Form : Screen("form/{id}") {
        fun createRoute(id: Int) = "form/$id"
    }
}
