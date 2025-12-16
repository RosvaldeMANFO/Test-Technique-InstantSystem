package com.instantsystem.news.domain.model

import android.os.Build
import android.os.Parcelable
import androidx.annotation.RequiresApi
import com.instantsystem.core.domain.model.Article
import com.instantsystem.news.utils.Utils.toIsoDateTime
import kotlinx.parcelize.Parcelize


@Parcelize
data class ArticleListItem(
    val title: String,
    val description: String,
    val author: String,
    val publishedAt: String,
    val urlToImage: String,
    val url: String,
    val content: String,
) : Parcelable {
    companion object {

        @RequiresApi(Build.VERSION_CODES.O)
        fun Article.toListItem(): ArticleListItem {
            return ArticleListItem(
                title = this.title.trim(),
                description = this.description?.trim() ?: "",
                author = this.author?.trim() ?: "",
                publishedAt = this.publishedAt.toIsoDateTime(),
                urlToImage = this.urlToImage ?: "",
                url = this.url,
                content = this.content?.trim() ?: "",
            )
        }
    }
}