package com.instantsystem.news.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


class ArticleDetailViewModel : ViewModel() {
    private val _eventChannel = Channel<ArticleDetailState.Companion.ArticleDetailEvent>()
    val eventFlow = _eventChannel.receiveAsFlow()

    fun onEvent(event: ArticleDetailState.Companion.ArticleDetailEvent) {
        viewModelScope.launch {
            _eventChannel.send(event)
        }
    }
}