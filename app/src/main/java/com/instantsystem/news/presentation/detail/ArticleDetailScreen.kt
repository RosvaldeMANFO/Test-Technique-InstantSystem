package com.instantsystem.news.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.instantsystem.news.R
import com.instantsystem.news.domain.model.ArticleListItem
import com.instantsystem.news.presentation.detail.components.ArticleDetail
import com.instantsystem.news.utils.Utils
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleDetailScreen(
    article: ArticleListItem,
    modifier: Modifier = Modifier,
    viewModel: ArticleDetailViewModel = koinViewModel(),
    showBackButton: Boolean = false,
    onNavigateBck: () -> Unit
) {

    val uriHandler = LocalUriHandler.current

    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collect { event ->
            when (event) {
                is ArticleDetailState.Companion.ArticleDetailEvent.OnOpenInBrowser -> {
                    uriHandler.openUri(event.url)
                }

                else -> {
                    onNavigateBck()
                }
            }
        }
    }


    Column(modifier) {
        TopAppBar(
            title = {
                Text(
                    text = if(showBackButton){
                        stringResource(R.string.news_detail)
                    } else {
                        article.sourceName
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                if (showBackButton) {
                    IconButton(
                        modifier = Modifier.testTag(Utils.TestTag.BACK_BUTTON.name),
                        onClick = {
                            viewModel.onEvent(ArticleDetailState.Companion.ArticleDetailEvent.NavigateBack)
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.round_arrow_back_24),
                            contentDescription = null
                        )
                    }
                } else null
            }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp)
        ) {
            ArticleDetail(
                article = article,
                onEvent = viewModel::onEvent,
            )
        }
    }
}