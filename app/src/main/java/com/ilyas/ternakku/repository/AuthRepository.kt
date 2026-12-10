package com.ilyas.ternakku.repository

import com.ilyas.ternakku.data.local.SessionManager
import com.ilyas.ternakku.data.model.request.LoginRequest
import com.ilyas.ternakku.data.model.request.RegisterRequest
import com.ilyas.ternakku.data.network.api.ApiService

class AuthRepository(
    private val apiService: ApiService,
    private val sessionManager: SessionManager
) {
    suspend fun login(request: LoginRequest) = apiService.login(request)
    
    suspend fun register(request: RegisterRequest) = apiService.register(request)
    
    suspend fun saveToken(token: String) {
        sessionManager.saveToken(token)
    }
    
    suspend fun clearToken() {
        sessionManager.clearToken()
    }
    
    fun getTokenFlow() = sessionManager.getTokenFlow()
}
