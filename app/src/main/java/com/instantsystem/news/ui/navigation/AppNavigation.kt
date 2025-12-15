package com.instantsystem.news.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.PaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.instantsystem.news.list.presentation.ArticlesScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
) {
    val adaptiveNavigator = rememberListDetailPaneScaffoldNavigator()
    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()

    navController.addOnDestinationChangedListener { _, destination, _ ->
        if (destination == Screen.Articles) {
            coroutineScope.launch {
                adaptiveNavigator.navigateBack()
            }
        }
    }

    ListDetailPaneScaffold(
        directive = PaneScaffoldDirective.Default,
        modifier = modifier.background(MaterialTheme.colorScheme.surface),
        scaffoldState = adaptiveNavigator.scaffoldState,
        listPane = {
            ArticlesScreen(Modifier.fillMaxSize())
        },
        detailPane = {
            NavHost(navController = navController, startDestination = Screen.Articles) {
                composable<Screen.Articles>{}
                composable<Screen.ArticleDetail>{ backStackEntry ->
                    val articleId = backStackEntry.arguments?.getString("articleId")
                    if (articleId != null) {
                        Box {  }
                    }
                }
            }
        }
    )
}