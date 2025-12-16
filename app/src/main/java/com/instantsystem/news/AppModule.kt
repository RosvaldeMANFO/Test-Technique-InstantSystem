package com.instantsystem.news

import com.instantsystem.core.data.ArticlesApiImpl
import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.news.data.ArticlesRepositoryImpl
import com.instantsystem.news.domain.ArticlesRepository
import com.instantsystem.news.domain.usecase.GetArticlesUseCase
import com.instantsystem.news.presentation.detail.ArticleDetailViewModel
import com.instantsystem.news.presentation.list.ArticlesViewModel
import com.instantsystem.news.utils.Utils.getDeviceLanguage
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val AppModule = module {
    single<ArticlesApi> {
        ArticlesApiImpl(
            baseUrl = BuildConfig.BASE_URL,
            apiKey = BuildConfig.API_KEY,
        )
    }

    single<ArticlesRepository> { ArticlesRepositoryImpl(articlesApi = get()) }
    single { GetArticlesUseCase(repository = get()) }

    viewModel {
        ArticlesViewModel(
            deviceLang = androidContext().getDeviceLanguage(),
            getArticlesUseCase = get()
        )
    }

    viewModel { ArticleDetailViewModel() }
}