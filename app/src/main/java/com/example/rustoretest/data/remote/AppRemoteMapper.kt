package com.example.rustoretest.data.remote

import com.example.rustoretest.data.remote.dto.AppDetailsDto
import com.example.rustoretest.data.remote.dto.AppListItemDto
import com.example.rustoretest.domain.model.AppDetails
import com.example.rustoretest.domain.model.AppListItem

class AppRemoteMapper {
    fun toDomain(dto: AppDetailsDto): AppDetails = AppDetails(
        id = dto.id,
        name = dto.name,
        developer = dto.developer,
        category = dto.category,
        ageRating = dto.ageRating,
        size = dto.size.toFloat(),
        iconUrl = dto.icon,
        screenshotUrlList = dto.screenshots,
        description = dto.description,
        isInWishlist = dto.isInWishlist
    )

    fun toDomain(dto: AppListItemDto): AppListItem = AppListItem(
        id = dto.id,
        name = dto.name,
        description = dto.description,
        category = dto.category,
        iconUrl = dto.icon
    )
}