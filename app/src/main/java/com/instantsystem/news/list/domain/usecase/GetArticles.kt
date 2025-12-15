package com.instantsystem.news.list.domain.usecase

import com.instantsystem.core.domain.model.Article
import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.SortingOrder
import com.instantsystem.news.list.domain.ArticlesRepository
import kotlinx.coroutines.flow.Flow

class GetArticlesUseCase(
    private val repository: ArticlesRepository
) {
    operator fun invoke(
        page: Int,
        language: String,
        sortingOrder: SortingOrder
    ): Flow<Result<List<Article>>> {
        val parameters = RequestParameters(
            page = page,
            language = language,
            sortingOrder = sortingOrder
        )
        return repository.getArticles(parameters)
    }
}