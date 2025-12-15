package com.instantsystem.news.domain

import com.instantsystem.core.domain.model.Article
import com.instantsystem.core.domain.model.RequestParameters
import kotlinx.coroutines.flow.Flow

interface ArticlesRepository {
    fun getArticles(parameters: RequestParameters): Flow<Result<List<Article>>>
}