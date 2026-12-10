package com.ilyas.ternakku.data.model.response

import com.google.gson.annotations.SerializedName

data class Hewan(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("nama")
    val nama: String,
    
    @SerializedName("jenis")
    val jenis: String,
    
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?,
    
    @SerializedName("harga")
    val harga: Int,
    
    @SerializedName("status")
    val status: String,
    
    @SerializedName("createdAt")
    val createdAt: String?,
    
    @SerializedName("updatedAt")
    val updatedAt: String?
)

data class HewanListResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: String,
    
    @SerializedName("data")
    val data: List<Hewan>?
)

data class HewanSingleResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: String,
    
    @SerializedName("data")
    val data: Hewan?
)

data class BaseResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: String
)
