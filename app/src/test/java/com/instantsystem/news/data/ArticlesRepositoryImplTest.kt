package com.instantsystem.news.data

import app.cash.turbine.test
import com.instantsystem.core.domain.ArticlesApi
import com.instantsystem.core.domain.model.Article
import com.instantsystem.core.domain.model.RequestParameters
import com.instantsystem.core.domain.model.RequestResponse
import com.instantsystem.core.domain.model.Source
import com.instantsystem.news.list.data.ArticlesRepositoryImpl
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ArticlesRepositoryImplTest {

    private lateinit var articlesApi: ArticlesApi
    private lateinit var articlesRepository: ArticlesRepositoryImpl

    @Before
    fun setUp() {
        articlesApi = mockk()
        articlesRepository = ArticlesRepositoryImpl(articlesApi)
    }

    @Test
    fun `getArticles returns success with a list of articles when api is successful`() = runTest {
        // ARRANGE
        val expectedArticles = listOf(
            Article(
                source = Source(id = null, name = "Test Source"),
                title = "Test Article 1",
                url = "http://test.com/1",
                urlToImage = null,
                author = "Author",
                content = null,
                description = null,
                publishedAt = "2024-01-01T00:00:00Z"
            )
        )
        val apiResponse = RequestResponse.ArticlesResponse(
            totalResults = expectedArticles.size,
            articles = expectedArticles
        )
        val requestParams = mockk<RequestParameters>()

        coEvery { articlesApi.getTopHeadlines(requestParams) } returns apiResponse

        // ACT & ASSERT
        articlesRepository.getArticles(requestParams).test {
            val result = awaitItem()

            // Assert
            assertTrue("Expected the result to be a success", result.isSuccess)

            // Assert
            assertEquals(expectedArticles, result.getOrNull())

            awaitComplete()
        }
    }

    @Test
    fun `getArticles returns failure when api returns an error`() = runTest {
        // ARRANGE
        val code = "apiKeyMissing"
        val message = "Your API key is missing."
        val apiResponse = RequestResponse.Error(
            code = code,
            message = message
        )
        val requestParams = mockk<RequestParameters>()

        coEvery { articlesApi.getTopHeadlines(requestParams) } returns apiResponse

        // ACT & ASSERT
        articlesRepository.getArticles(requestParams).test {
            val result = awaitItem()

            // Assert
            assertTrue("", result.isFailure)

            // Assert
            assertEquals(message, result.exceptionOrNull()?.message)

            awaitComplete()
        }
    }

    @Test
    fun `getArticles returns failure when api throws an exception`() = runTest {
        // ARRANGE
        val exception = RuntimeException("Network connection lost")
        val requestParams = mockk<RequestParameters>()
        coEvery { articlesApi.getTopHeadlines(requestParams) } throws exception

        // ACT & ASSERT
        articlesRepository.getArticles(requestParams).test {
            val result = awaitItem()

            // Assert
            assertTrue("", result.isFailure)

            // Assert
            assertEquals(exception, result.exceptionOrNull())

            awaitComplete()
        }
    }
}