package com.ilyas.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilyas.ternakku.data.model.request.LoginRequest
import com.ilyas.ternakku.data.model.request.RegisterRequest
import com.ilyas.ternakku.repository.AuthRepository
import com.ilyas.ternakku.utils.AppStrings
import com.ilyas.ternakku.utils.UIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<UIState<String>>(UIState.Idle)
    val loginState: StateFlow<UIState<String>> = _loginState

    private val _registerState = MutableStateFlow<UIState<String>>(UIState.Idle)
    val registerState: StateFlow<UIState<String>> = _registerState

    fun login(request: LoginRequest, strings: AppStrings) {
        viewModelScope.launch {
            _loginState.value = UIState.Loading
            try {
                val response = repository.login(request)
                if (response.isSuccessful && response.body() != null) {
                    val token = response.body()?.token
                    if (!token.isNullOrEmpty()) {
                        repository.saveToken(token)
                        _loginState.value = UIState.Success(strings.loginSuccess)
                    } else {
                        _loginState.value = UIState.Error(strings.tokenNotFound)
                    }
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _loginState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _loginState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun register(request: RegisterRequest, strings: com.ilyas.ternakku.utils.AppStrings) {
        viewModelScope.launch {
            _registerState.value = UIState.Loading
            try {
                val response = repository.register(request)
                if (response.isSuccessful) {
                    _registerState.value = UIState.Success(strings.registerSuccess)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _registerState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _registerState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.clearToken()
        }
    }

    fun resetStates() {
        _loginState.value = UIState.Idle
        _registerState.value = UIState.Idle
    }

    private fun parseError(errorBody: String?, strings: AppStrings): String {
        return try {
            if (!errorBody.isNullOrEmpty()) {
                val jsonObject = JSONObject(errorBody)
                
                // Check for express-validator array of errors
                if (jsonObject.has("errors")) {
                    val errorsArray = jsonObject.getJSONArray("errors")
                    if (errorsArray.length() > 0) {
                        return strings.translateBackendError(errorsArray.getJSONObject(0).getString("msg"))
                    }
                }
                
                // Fallback to standard message from controller
                if (jsonObject.has("message")) {
                    return strings.translateBackendError(jsonObject.getString("message"))
                }
                
                strings.generalError
            } else {
                strings.generalError
            }
        } catch (e: Exception) {
            strings.generalError
        }
    }
}
