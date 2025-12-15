package com.instantsystem.news.list.data

import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.core.domain.model.Article
import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse
import com.instantsystem.news.list.domain.ArticlesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ArticlesRepositoryImpl(
    private val articlesApi: ArticlesApi
): ArticlesRepository {

    override fun getArticles(parameters: RequestParameters): Flow<Result<List<Article>>> {
        return flow {
            try {
                val response = articlesApi.getTopHeadlines(parameters)
                when (response) {
                    is RequestResponse.ArticlesResponse -> {
                        emit(Result.success(response.articles))
                    }
                    is RequestResponse.Error -> {
                        emit(Result.failure(Exception(response.message)))
                    }
                }
            } catch (e: Exception) {
                emit(Result.failure(e))
            }
        }
    }
}