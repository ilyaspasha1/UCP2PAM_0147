package com.ilyas.ternakku.data.model.response

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("username")
    val username: String,
    
    @SerializedName("email")
    val email: String
)

data class RegisterResponse(
    @SerializedName("message")
    val message: String,
    
    @SerializedName("data")
    val data: User?
)

data class LoginResponse(
    @SerializedName("message")
    val message: String,
    
    @SerializedName("token")
    val token: String?,
    
    @SerializedName("user")
    val user: User?
)
