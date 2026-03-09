package com.example.rustoretest.data.appdetails

import com.example.rustoretest.domain.appdetails.Category
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AppListItemDto(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    @SerialName("iconUrl")
    val icon: String,
)