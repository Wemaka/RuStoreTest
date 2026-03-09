package com.example.rustoretest.data.appdetails

import com.example.rustoretest.domain.appdetails.AppDetails
import com.example.rustoretest.domain.appdetails.Category
import com.example.rustoretest.domain.applist.AppListItem
import kotlin.String

class AppDetailsMapper {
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
    )

    fun toDomain(dto: AppListItemDto): AppListItem = AppListItem(
        id = dto.id,
        name = dto.name,
        description = dto.description,
        category = dto.category,
        iconUrl = dto.icon,
    )
}