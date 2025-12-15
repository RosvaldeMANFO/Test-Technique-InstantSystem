package com.instantsystem.news.list.presentation

import com.instantsystem.core.domain.model.Article
import com.instantsystem.news.list.domain.model.ArticleListItem
import com.instantsystem.news.utils.UiText

sealed class ArticlesState{
    data object Loading : ArticlesState()
    data class Success(
        val items: List<ArticleListItem>,
        val canLoadMore: Boolean = true,
        val currentPage: Int = 0,
        val isLoadingMore: Boolean = false,
        val refresh: Boolean = false
    ) : ArticlesState()
    data class Error(val message: UiText) : ArticlesState()
    companion object {
        sealed class ArticlesEvent {
            data object OnRefresh : ArticlesEvent()
            data object OnLoadMore : ArticlesEvent()
            data class OnArticleSelected(val article: ArticleListItem) : ArticlesEvent()
        }
    }
    val isRefreshing: Boolean
        get() = this is Success && refresh
}