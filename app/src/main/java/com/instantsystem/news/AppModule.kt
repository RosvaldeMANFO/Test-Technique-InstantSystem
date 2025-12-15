package com.instantsystem.news

import com.instantsystem.core.data.ArticlesApiImpl
import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.news.list.data.ArticlesRepositoryImpl
import com.instantsystem.news.list.domain.ArticlesRepository
import com.instantsystem.news.list.domain.usecase.GetArticlesUseCase
import com.instantsystem.news.utils.Utils.getDeviceLanguage
import com.instantsystem.news.list.presentation.ArticlesViewModel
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
    single<ArticlesRepository> { ArticlesRepositoryImpl(get()) }
    single { GetArticlesUseCase(get()) }

    viewModel {
        ArticlesViewModel(
            deviceLang = androidContext().getDeviceLanguage(),
            getArticlesUseCase = get()
        )
    }
}