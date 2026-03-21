package com.example.rustoretest.data.remote

import com.example.rustoretest.data.remote.dto.AppListItemDto
import com.example.rustoretest.data.remote.dto.AppDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto

    @GET("catalog")
    suspend fun getAllApp(): List<AppListItemDto>

}