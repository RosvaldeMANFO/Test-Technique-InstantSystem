package com.instantsystem.news.list.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse
import com.instantsystem.news.list.domain.ArticlesRepository
import com.instantsystem.news.list.domain.model.ArticleListItem
import com.instantsystem.news.list.domain.model.ArticleListItem.Companion.toListItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ArticlesRepositoryImpl(
    private val articlesApi: ArticlesApi
) : ArticlesRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun getArticles(parameters: RequestParameters): Flow<Result<List<ArticleListItem>>> {
        return flow {
            try {
                val response = articlesApi.getTopHeadlines(parameters)
                when (response) {
                    is RequestResponse.ArticlesResponse -> {
                        emit(Result.success(response.articles.map {
                            it.toListItem()
                        }))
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