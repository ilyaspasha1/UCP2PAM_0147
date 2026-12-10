package com.ilyas.ternakku.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ilyas.ternakku.repository.AuthRepository
import com.ilyas.ternakku.repository.HewanRepository
import com.ilyas.ternakku.ui.viewmodel.AuthViewModel
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel

class ViewModelFactory(
    private val authRepository: AuthRepository,
    private val hewanRepository: HewanRepository
) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(authRepository) as T
        }
        if (modelClass.isAssignableFrom(HewanViewModel::class.java)) {
            return HewanViewModel(hewanRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

