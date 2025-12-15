package com.instantsystem.news.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    object Articles: Screen()

    @Serializable
    data class ArticleDetail(val articleUrl: String): Screen()
}