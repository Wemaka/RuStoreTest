package com.example.rustoretest.domain.appdetails

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Category {
    @SerialName("Приложения")
    APP,

    @SerialName("Игры")
    GAME,

    @SerialName("Производительность")
    PRODUCTIVITY,

    @SerialName("Социальные сети")
    SOCIAL,

    @SerialName("Образование")
    EDUCATION,

    @SerialName("Развлечения")
    ENTERTAINMENT,

    @SerialName("Музыка")
    MUSIC,

    @SerialName("Видео")
    VIDEO,

    @SerialName("Фотография")
    PHOTOGRAPHY,

    @SerialName("Здоровье")
    HEALTH,

    @SerialName("Спорт")
    SPORTS,

    @SerialName("Новости")
    NEWS,

    @SerialName("Книги")
    BOOKS,

    @SerialName("Бизнес")
    BUSINESS,

    @SerialName("Финансы")
    FINANCE,

    @SerialName("Путешествия")
    TRAVEL,

    @SerialName("Карты")
    MAPS,

    @SerialName("Еда")
    FOOD,

    @SerialName("Покупки")
    SHOPPING,

    @SerialName("Утилиты")
    UTILITIES,

    @SerialName("Здоровье и фитнес")
    HEALTH_FITNESS,

    @SerialName("Фото и видео")
    PHOTO_VIDEO,

    @SerialName("Еда и напитки")
    FOOD_DRINKS,

    @SerialName("Образ жизни")
    LIFESTYLE,

    @SerialName("Шопинг")
    SHOPPING_ALT,

    @SerialName("Навигация")
    NAVIGATION,

    @SerialName("Общение")
    COMMUNICATION,

    @SerialName("Книги и справочники")
    BOOKS_GUIDES,

    @SerialName("Погода")
    WEATHER
}

fun Category.toDisplayName(): String = when (this) {
    Category.APP -> "Приложения"
    Category.GAME -> "Игры"
    Category.PRODUCTIVITY -> "Производительность"
    Category.SOCIAL -> "Социальные сети"
    Category.EDUCATION -> "Образование"
    Category.ENTERTAINMENT -> "Развлечения"
    Category.MUSIC -> "Музыка"
    Category.VIDEO -> "Видео"
    Category.PHOTOGRAPHY -> "Фотография"
    Category.HEALTH -> "Здоровье"
    Category.SPORTS -> "Спорт"
    Category.NEWS -> "Новости"
    Category.BOOKS -> "Книги"
    Category.BUSINESS -> "Бизнес"
    Category.FINANCE -> "Финансы"
    Category.TRAVEL -> "Путешествия"
    Category.MAPS -> "Карты"
    Category.FOOD -> "Еда"
    Category.SHOPPING -> "Покупки"
    Category.UTILITIES -> "Утилиты"
    Category.HEALTH_FITNESS -> "Здоровье и фитнес"
    Category.PHOTO_VIDEO -> "Фото и видео"
    Category.FOOD_DRINKS -> "Еда и напитки"
    Category.LIFESTYLE -> "Образ жизни"
    Category.SHOPPING_ALT -> "Шопинг"
    Category.NAVIGATION -> "Навигация"
    Category.COMMUNICATION -> "Общение"
    Category.BOOKS_GUIDES -> "Книги и справочники"
    Category.WEATHER -> "Погода"
}