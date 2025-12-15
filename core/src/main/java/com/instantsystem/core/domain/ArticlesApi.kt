package com.instantsystem.core.domain

import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse

interface ArticlesApi {
    suspend fun getArticles(parameters: RequestParameters): RequestResponse
}