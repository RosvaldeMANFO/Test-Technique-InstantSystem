package com.instantsystem.news.list.presentation

import com.instantsystem.core.domain.model.Article

sealed class ArticlesState{
    object Loading : ArticlesState()
    data class Success(
        val articles: List<Article>,
        val canLoadMore: Boolean = true,
        val currentPage: Int = 0,
        val loadingMore: Boolean = false
    ) : ArticlesState()
    data class Error(val message: String) : ArticlesState()

}