package com.instantsystem.news

import android.app.Application
import com.instantsystem.core.data.ArticlesApiImpl
import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.core.domain.model.Article
import com.instantsystem.core.domain.model.RequestResponse
import com.instantsystem.core.domain.model.Source
import com.instantsystem.news.data.ArticlesRepositoryImpl
import com.instantsystem.news.domain.ArticlesRepository
import com.instantsystem.news.domain.usecase.GetArticlesUseCase
import com.instantsystem.news.presentation.detail.ArticleDetailViewModel
import com.instantsystem.news.presentation.list.ArticlesViewModel
import com.instantsystem.news.utils.Utils.getDeviceLanguage
import io.mockk.coEvery
import io.mockk.mockk
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class NewsApplicationTest : Application() {

    val mockModule = module {
        single<ArticlesApi> {
            mockk<ArticlesApiImpl> {
                coEvery { getTopHeadlines(any()) } returns
                        RequestResponse.ArticlesResponse(
                            totalResults = 20,
                            articles = getFakeArticles()
                        )

            }
        }

        single<ArticlesRepository> { ArticlesRepositoryImpl(get()) }

        single { GetArticlesUseCase(repository = get()) }

        viewModel {
            ArticlesViewModel(
                deviceLang = androidContext().getDeviceLanguage(),
                getArticlesUseCase = get()
            )
        }

        viewModel { ArticleDetailViewModel() }
    }

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@NewsApplicationTest)
            modules(mockModule)
        }
    }


    companion object {

        fun getFakeArticles(): List<Article> {
            val result = mutableListOf<Article>()
            for (i in 1..20) {
                val article = Article(
                    source = Source(
                        id = "source-$i",
                        name = "Source $i",
                    ),
                    title = "Test Article $i",
                    content = "This is the content of test article $i.",
                    author = "Author $i",
                    publishedAt = "2024-01-${if (i < 10) "0$i" else i}",
                    description = "This is a description for test article $i.",
                    url = "https://example.com/test-article-$i",
                    urlToImage = "\"https://ichef.bbci.co.uk/news/1024/branded_news/5cb1/live/c18190c0-da53-11f0-aae2-2191c0e48a3b.jpg",
                )
                result.add(article)
            }
            return result
        }
    }
}