package com.instantsystem.news.list.domain.model

import android.os.Build
import androidx.annotation.RequiresApi
import com.instantsystem.core.domain.model.Article
import com.instantsystem.news.utils.Utils.toIsoDateTime

data class ArticleListItem(
    val title: String,
    val author: String,
    val publishedAt: String,
    val urlToImage: String,
) {
    companion object {
        @RequiresApi(Build.VERSION_CODES.O)
        fun Article.toListItem(): ArticleListItem {
            return ArticleListItem(
                title = this.title.trim(),
                author = this.author?.trim() ?: "",
                publishedAt = this.publishedAt.toIsoDateTime(),
                urlToImage = this.urlToImage ?: "",
            )
        }
    }
}