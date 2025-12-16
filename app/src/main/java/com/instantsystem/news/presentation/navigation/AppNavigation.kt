package com.instantsystem.news.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.PaneAdaptedValue
import androidx.compose.material3.adaptive.navigation.BackNavigationBehavior
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.window.core.layout.WindowWidthSizeClass
import com.instantsystem.news.domain.model.ArticleListItem
import com.instantsystem.news.presentation.detail.ArticleDetailScreen
import com.instantsystem.news.presentation.list.ArticlesScreen
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
) {
    val scaffoldNavigator = rememberListDetailPaneScaffoldNavigator<ArticleListItem>()
    val scope = rememberCoroutineScope()
    val backNavigationBehavior = BackNavigationBehavior.PopUntilScaffoldValueChange
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val showBackIcon by remember {
        derivedStateOf {
            scaffoldNavigator.scaffoldValue[
                ListDetailPaneScaffoldRole.Detail
            ] == PaneAdaptedValue.Expanded && windowSizeClass.windowWidthSizeClass ==
                    WindowWidthSizeClass.COMPACT
        }
    }

    ArticlesScreen(Modifier.fillMaxSize()) { articleId ->
        scope.launch {
            scaffoldNavigator.navigateTo(
                ListDetailPaneScaffoldRole.Detail,
                articleId
            )
        }
    }
    NavigableListDetailPaneScaffold(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        navigator = scaffoldNavigator,
        listPane = {
            ArticlesScreen(Modifier.fillMaxSize()) { articleId ->
                scope.launch {
                    scaffoldNavigator.navigateTo(
                        ListDetailPaneScaffoldRole.Detail,
                        articleId
                    )
                }
            }
        },
        detailPane = {
            AnimatedPane {
                scaffoldNavigator.currentDestination?.contentKey?.let {
                    ArticleDetailScreen(
                        article = it,
                        modifier = Modifier.fillMaxSize(),
                        viewModel = koinViewModel { parametersOf(it) },
                        showBackButton = showBackIcon,
                    ) {
                        scope.launch {
                            scaffoldNavigator.navigateBack(backNavigationBehavior)
                        }
                    }
                }
            }
        }
    )
}