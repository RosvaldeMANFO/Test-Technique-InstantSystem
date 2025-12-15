package com.instantsystem.news

import com.instantsystem.core.data.ArticlesApiImpl
import com.instantsystem.core.domain.ArticlesApi
import org.koin.dsl.module

val AppModule = module {
    single<ArticlesApi> {
        ArticlesApiImpl(
            baseUrl = BuildConfig.BASE_URL,
            apiKey = BuildConfig.API_KEY,
        )
    }
}