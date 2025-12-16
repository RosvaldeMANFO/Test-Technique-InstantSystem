package com.instantsystem.news.presentation.detail

sealed class ArticleDetailState{
    companion object {
        sealed class ArticleDetailEvent {
            data object NavigateBack : ArticleDetailEvent()
            data class OnOpenInBrowser(val url: String) : ArticleDetailEvent()
        }
    }
}