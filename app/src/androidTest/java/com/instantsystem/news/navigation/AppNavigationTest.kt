package com.instantsystem.news.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.instantsystem.news.presentation.navigation.AppNavigation
import com.instantsystem.news.ui.theme.NewsTheme
import com.instantsystem.news.utils.Utils
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun when_navigateToDetailAndBack_isSuccessful_onCompactScreen() {
        // Arrange,
        composeTestRule.setContent {
            Box(
                modifier = Modifier.size(
                    width = COMPACT_SCREEN_WIDTH,
                    height = COMPACT_SCREEN_HEIGHT
                )
            ) {
                NewsTheme {
                    AppNavigation()
                }
            }
        }

        val articleList = composeTestRule
            .onAllNodesWithTag(Utils.TestTag.ARTICLE_LIST.name)
            .onLast()
            .assertIsDisplayed()
        val articleTitleToFind = "Test Article 10"
        val articleMatcher = hasText(articleTitleToFind, substring = true)

        // Act
        articleList.performScrollToNode(articleMatcher)
        composeTestRule.onNode(articleMatcher).performClick()

        // Assert
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(Utils.TestTag.ARTICLE_TITLE.name).assertIsDisplayed()
        composeTestRule.onNodeWithTag(Utils.TestTag.ARTICLE_IMAGE.name).assertIsDisplayed()


        // --- Flow Part 2 ---

        // Arrange
        val backButton = composeTestRule.onNodeWithTag(Utils.TestTag.BACK_BUTTON.name)

        // Act
        backButton.performClick()

        // Assert
        composeTestRule.waitForIdle()
        articleList.assertIsDisplayed()
        backButton.assertDoesNotExist()
    }

    @Test
    fun when_selectArticleInList_detailIsDisplayed_onLargeScreen() {
        // Arrange,
        composeTestRule.setContent {
            Box(
                modifier = Modifier.size(
                    width = EXPANDED_SCREEN_WIDTH,
                    height = EXPANDED_SCREEN_HEIGHT
                )
            ) {
                NewsTheme {
                    AppNavigation()
                }
            }
        }

        val articleList = composeTestRule
            .onAllNodesWithTag(Utils.TestTag.ARTICLE_LIST.name)
            .onFirst()
            .assertIsDisplayed()
        val articleTitleToFind = "Test Article 15"
        val articleMatcher = hasText(articleTitleToFind, substring = true)

        // Act
        articleList.performScrollToNode(articleMatcher)
        composeTestRule.onNode(articleMatcher).performClick()

        // Assert
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(Utils.TestTag.ARTICLE_TITLE.name).assertIsDisplayed()
        composeTestRule.onNodeWithTag(Utils.TestTag.ARTICLE_IMAGE.name).assertIsDisplayed()
        articleList.assertIsDisplayed()
    }

    companion object {
        private val COMPACT_SCREEN_WIDTH = 400.dp
        private val COMPACT_SCREEN_HEIGHT = 800.dp

        private val EXPANDED_SCREEN_WIDTH = 1200.dp
        private val EXPANDED_SCREEN_HEIGHT = 800.dp
    }
}