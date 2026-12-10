package com.ilyas.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.ilyas.ternakku.data.local.SessionManager
import com.ilyas.ternakku.data.network.ApiClient
import com.ilyas.ternakku.repository.AuthRepository
import com.ilyas.ternakku.repository.HewanRepository
import com.ilyas.ternakku.ui.navigation.NavGraph
import com.ilyas.ternakku.ui.theme.TernakKUTheme
import com.ilyas.ternakku.ui.viewmodel.AuthViewModel
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel
import com.ilyas.ternakku.utils.LocalAppStrings
import com.ilyas.ternakku.utils.StringsEn
import com.ilyas.ternakku.utils.StringsId
import com.ilyas.ternakku.utils.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 1. Initialize Local Storage (DataStore)
        val sessionManager = SessionManager(applicationContext)
        
        // 2. Inject SessionManager into ApiClient interceptor
        ApiClient.init(sessionManager)
        
        // 3. Setup Repository and ViewModel Factory
        val authRepository = AuthRepository(ApiClient.apiService, sessionManager)
        val hewanRepository = HewanRepository(ApiClient.apiService)
        val viewModelFactory = ViewModelFactory(authRepository, hewanRepository)

        setContent {
            TernakKUTheme {
                val navController = rememberNavController()
                
                val language by sessionManager.getLanguageFlow().collectAsState(initial = "id")
                val appStrings = if (language == "en") StringsEn else StringsId

                CompositionLocalProvider(LocalAppStrings provides appStrings) {
                    // Construct ViewModels utilizing the factory
                    val authViewModel: AuthViewModel = viewModel(factory = viewModelFactory)
                    val hewanViewModel: HewanViewModel = viewModel(factory = viewModelFactory)
    
                    NavGraph(
                        navController = navController,
                        authViewModel = authViewModel,
                        hewanViewModel = hewanViewModel,
                        sessionManager = sessionManager
                    )
                }
            }
        }
    }
}
