package com.example.rustoretest.domain.model

import com.example.rustoretest.domain.utils.Category

data class AppDetails(
    val id: String,
    val name: String,
    val developer: String,
    val category: Category,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshotUrlList: List<String>?,
    val description: String,
    val isInWishlist: Boolean,
)