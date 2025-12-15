package com.instantsystem.core.data

import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.url
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ArticlesApiImpl(
    val baseUrl: String,
    val apiKey: String,
    val engine: HttpClientEngine = OkHttp.create(),
): ArticlesApi {

    private val jsonConfig = Json {
        ignoreUnknownKeys = true
        useAlternativeNames = false
        encodeDefaults = false
        explicitNulls = false
    }

    private val client = HttpClient(engine) {

        install(ContentNegotiation) {
            json(jsonConfig)
        }

        install(WebSockets)

        install(Logging) {
            level = LogLevel.ALL
        }

        install(HttpTimeout) {
            requestTimeoutMillis = DEFAULT_TIMEOUT
            connectTimeoutMillis = DEFAULT_TIMEOUT
            socketTimeoutMillis = DEFAULT_TIMEOUT
        }

        install(Auth) {
            bearer {
                BearerTokens(
                    accessToken = apiKey,
                    refreshToken = null
                )
            }
        }

        defaultRequest {
            url(baseUrl)
        }
    }

    override suspend fun getArticles(parameters: RequestParameters): RequestResponse {
        val response = client.get {
            url(Endpoints.EVERYTHING.value)
            parameter("page", parameters.page)
            parameter("language", parameters.language)
            parameter("sortBy", parameters.sortingOrder.value)
        }

        return when(response.status){
            HttpStatusCode.OK -> response.body<RequestResponse.ArticlesResponse>()
            else -> response.body<RequestResponse.Error>()
        }
    }

    companion object {
        const val DEFAULT_TIMEOUT = 30_000L

        enum class Endpoints(val value: String) {
            EVERYTHING("everything"),
        }
    }
}