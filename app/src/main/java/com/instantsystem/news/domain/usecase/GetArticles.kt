package com.instantsystem.news.domain.usecase

import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.news.domain.ArticlesRepository
import com.instantsystem.news.domain.model.ArticleListItem
import kotlinx.coroutines.flow.Flow

class GetArticlesUseCase(
    private val repository: ArticlesRepository
) {
    operator fun invoke(
        page: Int,
        language: String,
    ): Flow<Result<List<ArticleListItem>>> {
        val parameters = RequestParameters(
            page = page,
            language = language,
        )
        return repository.getArticles(parameters)
    }
}