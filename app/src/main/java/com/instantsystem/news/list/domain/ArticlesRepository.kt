package com.instantsystem.news.list.domain

import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.news.list.domain.model.ArticleListItem
import kotlinx.coroutines.flow.Flow

interface ArticlesRepository {
    fun getArticles(parameters: RequestParameters): Flow<Result<List<ArticleListItem>>>
}