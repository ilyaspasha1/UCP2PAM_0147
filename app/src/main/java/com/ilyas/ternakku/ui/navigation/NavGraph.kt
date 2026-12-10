package com.ilyas.ternakku.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.rememberCoroutineScope
import com.ilyas.ternakku.data.local.SessionManager
import com.ilyas.ternakku.ui.screen.auth.LoginScreen
import com.ilyas.ternakku.ui.screen.auth.RegisterScreen
import com.ilyas.ternakku.ui.screen.hewan.DetailScreen
import com.ilyas.ternakku.ui.screen.hewan.FormHewanScreen
import com.ilyas.ternakku.ui.screen.hewan.HomeScreen
import com.ilyas.ternakku.ui.viewmodel.AuthViewModel
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    hewanViewModel: HewanViewModel,
    sessionManager: SessionManager
) {
    // Use produceState to observe token securely, initial state is "LOADING" to prevent premature navigation
    val tokenState by produceState<String?>(initialValue = "LOADING") {
        sessionManager.getTokenFlow().collect { token ->
            value = token ?: ""
        }
    }
    
    val currentLang by sessionManager.getLanguageFlow().collectAsState(initial = "id")
    val coroutineScope = rememberCoroutineScope()

    if (tokenState == "LOADING") {
        // Show a loading screen while checking DataStore
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        // Now safely resolve the destination
        val startDestination = if (tokenState.isNullOrEmpty()) Screen.Login.route else Screen.Home.route

        NavHost(navController = navController, startDestination = startDestination) {
        
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onNavigateToLogin = { navController.popBackStack() },
                onRegisterSuccess = {
                    // Navigate back to login on success
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = hewanViewModel,
                currentLanguage = currentLang,
                onToggleLanguage = {
                    val newLang = if (currentLang == "id") "en" else "id"
                    coroutineScope.launch { sessionManager.saveLanguage(newLang) }
                },
                onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                onNavigateToForm = { navController.navigate(Screen.Form.createRoute(-1)) },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            DetailScreen(
                viewModel = hewanViewModel,
                hewanId = id,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { navController.navigate(Screen.Form.createRoute(it)) }
            )
        }
        
        composable(
            route = Screen.Form.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            FormHewanScreen(
                viewModel = hewanViewModel,
                hewanId = id,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
}

