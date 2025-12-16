package com.instantsystem.news.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Destination {

    @Serializable
    object Articles: Destination()

    @Serializable
    data object ArticleDetail: Destination()
}