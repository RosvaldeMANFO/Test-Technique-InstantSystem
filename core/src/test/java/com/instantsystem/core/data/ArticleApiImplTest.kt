package com.instantsystem.core.data

import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse
import com.instantsystem.core.domain.model.SortingOrder
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.utils.io.ByteReadChannel
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertTrue

class ArticlesApiImplTest {

    @Test
    fun `getArticles returns ArticlesResponse on success`() = runTest {
        // Arrange
        val mockEngine = MockEngine {
            respond(
                content = ByteReadChannel("""{"status":"ok","totalResults":1,"articles":[]}"""),
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val api = ArticlesApiImpl(
            baseUrl = "https://my.api.com/",
            apiKey = "my-secret-api-key",
            engine = mockEngine
        )

        // Act
        val parameters =
            RequestParameters(page = 1, language = "en", sortingOrder = SortingOrder.POPULARITY)
        val result = api.getTopHeadlines(parameters)

        // Assert
        assertTrue(result is RequestResponse.ArticlesResponse)
    }

    @Test
    fun `getArticles returns Error on failure`() = runTest {
        // Arrange
        val mockEngine = MockEngine { request ->
            respond(
                content = ByteReadChannel("""{"status":"error","code":"apiKeyInvalid","message":"Your API key is invalid."}"""),
                status = HttpStatusCode.Unauthorized,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val api = ArticlesApiImpl(
            baseUrl = "https://my.api.com/",
            apiKey = "my-secret-api-key",
            engine = mockEngine
        )

        // Act
        val parameters = RequestParameters(page = 1, language = "en", sortingOrder = SortingOrder.POPULARITY)
        val result = api.getTopHeadlines(parameters)

        // Assert
        assertTrue(result is RequestResponse.Error)
    }
}
