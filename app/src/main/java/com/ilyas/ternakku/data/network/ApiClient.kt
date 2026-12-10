package com.ilyas.ternakku.data.network

import com.ilyas.ternakku.data.local.SessionManager
import com.ilyas.ternakku.data.network.api.ApiService
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Singleton object for configuring and providing the Retrofit instance.
 * Automatically injects the JWT Authorization token into requests.
 */
object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:3000/"
    
    private var sessionManager: SessionManager? = null

    fun init(manager: SessionManager) {
        sessionManager = manager
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
        redactHeader("Authorization")
    }

    private val authInterceptor = Interceptor { chain ->
        val request = chain.request()
        
        // Fetch token blockingly since interceptor is synchronous
        val token = runBlocking { sessionManager?.getToken() }
        
        if (!token.isNullOrEmpty()) {
            val newRequest = request.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
            return@Interceptor chain.proceed(newRequest)
        }
        
        chain.proceed(request)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}
