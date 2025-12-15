package com.instantsystem.news.list.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.Center
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.instantsystem.news.list.presentation.ArticlesState
import com.instantsystem.news.list.presentation.ArticlesState.Companion.ArticlesEvent

@Composable
fun ArticlesList(
    state: ArticlesState.Success,
    modifier: Modifier = Modifier,
    onEvent: (ArticlesEvent) -> Unit,
) {

    val lazyListState = rememberLazyListState()

    LaunchedEffect(lazyListState) {
        snapshotFlow { lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1 }
            .collect { index ->
                if (index > 0 && index >= state.items.size - 3) {
                    onEvent(ArticlesEvent.OnLoadMore)
                }
            }
    }

    if(state.items.isNotEmpty()){
        LazyColumn(
            state = lazyListState,
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(state.items.size) { index ->
                val article = state.items[index]
                ArticleItem(
                    article = article,
                    modifier = Modifier,
                    onEvent = { onEvent(ArticlesEvent.OnArticleSelected(article)) }
                )
            }
            if(state.isLoadingMore) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically,
                        horizontalArrangement = Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}