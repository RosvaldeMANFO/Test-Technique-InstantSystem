package com.instantsystem.news.presentation.detail.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.instantsystem.news.R
import com.instantsystem.news.domain.model.ArticleListItem
import com.instantsystem.news.presentation.detail.ArticleDetailState
import com.instantsystem.news.utils.Utils

@Composable
fun ArticleDetail(
    article: ArticleListItem,
    modifier: Modifier = Modifier,
    onEvent: (ArticleDetailState.Companion.ArticleDetailEvent) -> Unit = {},
) {

    val lazyListState = rememberLazyListState()
    Card {
        LazyColumn(
            state = lazyListState,
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                AsyncImage(
                    model = article.urlToImage,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .testTag(Utils.TestTag.ARTICLE_IMAGE.name)
                )
            }
            stickyHeader {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .testTag(Utils.TestTag.ARTICLE_TITLE.name)
                            .fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = article.author,
                            Modifier.weight(1f),
                            style = MaterialTheme.typography.bodySmall,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                        )
                        Text(
                            text = article.publishedAt,
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.End,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = article.description,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            textAlign = TextAlign.Justify
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                    Text(
                        text = article.content,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            textAlign = TextAlign.Justify
                        ),
                        modifier = Modifier
                            .testTag(Utils.TestTag.ARTICLE_CONTENT.name)
                            .fillMaxWidth()
                    )
                    Text(
                        text = stringResource(R.string.read_more),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.primary,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .padding(8.dp)
                            .testTag(Utils.TestTag.ARTICLE_LINK.name)
                            .clickable {
                                onEvent(
                                    ArticleDetailState.Companion.ArticleDetailEvent.OnOpenInBrowser(
                                        article.url
                                    )
                                )
                            }
                    )
                }
            }
        }
    }
}

