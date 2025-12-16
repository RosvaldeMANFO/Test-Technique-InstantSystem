package com.instantsystem.news.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.instantsystem.news.R
import com.instantsystem.news.domain.model.ArticleListItem
import com.instantsystem.news.presentation.list.components.ArticlesList
import com.instantsystem.news.ui.components.LoadingIndicator
import com.instantsystem.news.ui.components.MessageBox
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticlesScreen(
    modifier: Modifier = Modifier,
    viewModel: ArticlesViewModel = koinViewModel(),
    onArticleSelected: (ArticleListItem) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val verticalScrollSate = rememberScrollState()
    val columnModifier by remember {
        derivedStateOf {
            if (state is ArticlesState.Success) {
                modifier
            } else {
                modifier.verticalScroll(verticalScrollSate)
            }
        }
    }
    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                is ArticlesState.Companion.ArticlesEvent.OnArticleSelected -> {
                    onArticleSelected(event.item)
                }

                else -> {}
            }
        }
    }

    Column(modifier) {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        )

        PullToRefreshBox(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center,
            isRefreshing = state.isRefreshing,
            onRefresh = {
                viewModel.onEvent(event = ArticlesState.Companion.ArticlesEvent.OnRefresh)
            }
        ) {
            Column(
                columnModifier,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (state) {
                    is ArticlesState.Loading -> {
                        LoadingIndicator()
                    }

                    is ArticlesState.Error -> {
                        MessageBox((state as ArticlesState.Error).message)
                    }

                    is ArticlesState.Success -> {
                        ArticlesList(
                            state = (state as ArticlesState.Success),
                            onEvent = viewModel::onEvent
                        )
                    }
                }
            }
        }
    }
}