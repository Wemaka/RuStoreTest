package com.example.rustoretest.data.remote.dto

import com.example.rustoretest.domain.utils.Category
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