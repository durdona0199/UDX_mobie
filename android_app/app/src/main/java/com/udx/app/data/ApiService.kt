package com.udx.app.data

import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("token")
    suspend fun login(
        @Field("username") phone: String,
        @Field("password") password: String
    ): TokenResponse

    @GET("products/")
    suspend fun getProducts(): List<ProductRemote>
}
