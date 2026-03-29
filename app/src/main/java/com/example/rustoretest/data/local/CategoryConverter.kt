package com.example.rustoretest.data.local

import androidx.room.TypeConverter
import com.example.rustoretest.domain.utils.Category

class CategoryConverter {
    @TypeConverter
    fun fromCategory(category: Category): String = category.name

    @TypeConverter
    fun toCategory(categoryName: String): Category = Category.valueOf(categoryName)
}