package com.ilyas.ternakku.data.model.request

import com.google.gson.annotations.SerializedName

data class HewanRequest(
    @SerializedName("nama")
    val nama: String,
    
    @SerializedName("jenis")
    val jenis: String,
    
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?, // Format: YYYY-MM-DD
    
    @SerializedName("harga")
    val harga: Int,
    
    @SerializedName("status")
    val status: String? // Enum: "tersedia" or "terjual"
)
