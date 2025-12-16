package com.instantsystem.news.presentation.list.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.instantsystem.news.R
import com.instantsystem.news.presentation.list.ArticlesState
import com.instantsystem.news.ui.components.MessageBox
import com.instantsystem.news.utils.UiText

@Composable
fun ArticlesList(
    state: ArticlesState.Success,
    modifier: Modifier = Modifier,
    onEvent: (ArticlesState.Companion.ArticlesEvent) -> Unit,
) {

    val lazyListState = rememberLazyListState()

    LaunchedEffect(lazyListState) {
        snapshotFlow { lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1 }
            .collect { index ->
                if (index > 0 && index >= state.items.size - 3) {
                    onEvent(ArticlesState.Companion.ArticlesEvent.OnLoadMore)
                }
            }
    }

    Box {
        if (state.items.isNotEmpty()) {
            LazyColumn(
                state = lazyListState,
                modifier = modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(state.items) { article ->
                    ArticleItem(
                        article = article,
                        modifier = Modifier,
                        onEvent = onEvent
                    )
                }
                if (state.isLoadingMore) {
                    item {
                        CircularProgressIndicator()
                    }
                }
            }
        } else {
            MessageBox(UiText.StringResource(R.string.empty_top_headlines))
        }
    }
}