package com.udx.app.data

import com.google.gson.annotations.SerializedName

// Auth Models
data class TokenResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("token_type") val tokenType: String
)

// User Models
data class User(
    val id: String,
    val phone: String,
    val name: String?,
    val role: String,
    val avatar: String?
)

// Product Models
data class ProductRemote(
    val id: String,
    val name: String,
    val price: Double,
    val unit: String,
    val image: String,
    val description: String,
    @SerializedName("seller_id") val sellerId: String,
    @SerializedName("category_id") val categoryId: String,
    val rating: Float,
    @SerializedName("review_count") val reviewCount: Int
)
