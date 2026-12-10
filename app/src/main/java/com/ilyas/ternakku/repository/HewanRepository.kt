package com.ilyas.ternakku.repository

import com.ilyas.ternakku.data.model.request.HewanRequest
import com.ilyas.ternakku.data.network.api.ApiService

/**
 * Repository class handling all API operations for Hewan (Livestock) entities.
 * Acts as the single source of truth for the HewanViewModel.
 */
class HewanRepository(private val apiService: ApiService) {
    suspend fun getAllHewan() = apiService.getAllHewan()
    suspend fun getHewanById(id: Int) = apiService.getHewanById(id)
    suspend fun createHewan(request: HewanRequest) = apiService.createHewan(request)
    suspend fun updateHewan(id: Int, request: HewanRequest) = apiService.updateHewan(id, request)
    suspend fun deleteHewan(id: Int) = apiService.deleteHewan(id)
}
