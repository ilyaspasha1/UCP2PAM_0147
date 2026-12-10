package com.ilyas.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilyas.ternakku.data.model.request.HewanRequest
import com.ilyas.ternakku.data.model.response.Hewan
import com.ilyas.ternakku.repository.HewanRepository
import com.ilyas.ternakku.utils.AppStrings
import com.ilyas.ternakku.utils.UIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject

class HewanViewModel(private val repository: HewanRepository) : ViewModel() {

    private val _hewanListState = MutableStateFlow<UIState<List<Hewan>>>(UIState.Idle)
    val hewanListState: StateFlow<UIState<List<Hewan>>> = _hewanListState

    private val _hewanDetailState = MutableStateFlow<UIState<Hewan>>(UIState.Idle)
    val hewanDetailState: StateFlow<UIState<Hewan>> = _hewanDetailState

    private val _actionState = MutableStateFlow<UIState<String>>(UIState.Idle)
    val actionState: StateFlow<UIState<String>> = _actionState

    fun getHewanList(strings: AppStrings) {
        viewModelScope.launch {
            _hewanListState.value = UIState.Loading
            try {
                val response = repository.getAllHewan()
                if (response.isSuccessful) {
                    val data = response.body()?.data ?: emptyList()
                    _hewanListState.value = UIState.Success(data)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _hewanListState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _hewanListState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun getHewanById(id: Int, strings: com.ilyas.ternakku.utils.AppStrings) {
        viewModelScope.launch {
            _hewanDetailState.value = UIState.Loading
            try {
                val response = repository.getHewanById(id)
                if (response.isSuccessful && response.body()?.data != null) {
                    _hewanDetailState.value = UIState.Success(response.body()!!.data!!)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _hewanDetailState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _hewanDetailState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun createHewan(request: HewanRequest, strings: com.ilyas.ternakku.utils.AppStrings) {
        viewModelScope.launch {
            _actionState.value = UIState.Loading
            try {
                val response = repository.createHewan(request)
                if (response.isSuccessful) {
                    _actionState.value = UIState.Success(strings.addSuccess)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _actionState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _actionState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun updateHewan(id: Int, request: HewanRequest, strings: com.ilyas.ternakku.utils.AppStrings) {
        viewModelScope.launch {
            _actionState.value = UIState.Loading
            try {
                val response = repository.updateHewan(id, request)
                if (response.isSuccessful) {
                    _actionState.value = UIState.Success(strings.updateSuccess)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _actionState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _actionState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun deleteHewan(id: Int, strings: com.ilyas.ternakku.utils.AppStrings) {
        viewModelScope.launch {
            _actionState.value = UIState.Loading
            try {
                val response = repository.deleteHewan(id)
                if (response.isSuccessful) {
                    _actionState.value = UIState.Success(strings.deleteSuccess)
                } else {
                    val errorMsg = parseError(response.errorBody()?.string(), strings)
                    _actionState.value = UIState.Error(errorMsg)
                }
            } catch (e: Exception) {
                _actionState.value = UIState.Error(strings.networkError)
            }
        }
    }

    fun resetActionState() {
        _actionState.value = UIState.Idle
    }
    
    fun resetDetailState() {
        _hewanDetailState.value = UIState.Idle
    }

    private fun parseError(errorBody: String?, strings: AppStrings): String {
        return try {
            if (!errorBody.isNullOrEmpty()) {
                val jsonObject = JSONObject(errorBody)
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
