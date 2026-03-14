package com.example.rustoretest.data.appdetails

import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto

    @GET("catalog")
    suspend fun getAllApp(): List<AppListItemDto>
}