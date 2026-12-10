package com.ilyas.ternakku.data.network.api

import com.ilyas.ternakku.data.model.request.HewanRequest
import com.ilyas.ternakku.data.model.request.LoginRequest
import com.ilyas.ternakku.data.model.request.RegisterRequest
import com.ilyas.ternakku.data.model.response.BaseResponse
import com.ilyas.ternakku.data.model.response.HewanListResponse
import com.ilyas.ternakku.data.model.response.HewanSingleResponse
import com.ilyas.ternakku.data.model.response.LoginResponse
import com.ilyas.ternakku.data.model.response.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    // --- Authentication Endpoints ---
    @POST("api/v1/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    // --- Livestock (Hewan) Endpoints ---
    // Note: The Authorization token is now automatically attached via OkHttp Interceptor
    @GET("api/v1/hewan")
    suspend fun getAllHewan(): Response<HewanListResponse>

    @GET("api/v1/hewan/{id}")
    suspend fun getHewanById(@Path("id") id: Int): Response<HewanSingleResponse>

    @POST("api/v1/hewan")
    suspend fun createHewan(@Body request: HewanRequest): Response<HewanSingleResponse>

    @PUT("api/v1/hewan/{id}")
    suspend fun updateHewan(
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): Response<HewanSingleResponse>

    @DELETE("api/v1/hewan/{id}")
    suspend fun deleteHewan(@Path("id") id: Int): Response<BaseResponse>
}
