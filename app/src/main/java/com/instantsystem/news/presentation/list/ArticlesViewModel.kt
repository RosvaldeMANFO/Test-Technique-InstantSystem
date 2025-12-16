package com.instantsystem.news.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.instantsystem.news.domain.usecase.GetArticlesUseCase
import com.instantsystem.news.utils.UiText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.instantsystem.news.R
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow


class ArticlesViewModel(
    private val deviceLang: String,
    private val getArticlesUseCase: GetArticlesUseCase
) : ViewModel() {

    private var _state = MutableStateFlow<ArticlesState>(ArticlesState.Loading)
    val state = _state.onStart {
        loadArticles()
    }.stateIn(
        viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ArticlesState.Loading,
    )
    private val _eventChannel = Channel<ArticlesState.Companion.ArticlesEvent>()
    val eventFlow = _eventChannel.receiveAsFlow()

    private suspend fun loadArticles(page: Int = 1) {
        _state.update {
            when (it) {
                is ArticlesState.Loading -> it
                is ArticlesState.Error -> ArticlesState.Loading
                is ArticlesState.Success -> it.copy(isLoadingMore = true)
            }
        }
        with(Dispatchers.IO) {
            getArticlesUseCase(
                language = deviceLang,
                page = page,
            )
        }.collect { result ->
            _state.update { oldState ->
                result.fold(
                    onFailure = {
                        ArticlesState.Error(message = it.message?.let { message ->
                            UiText.DynamicString(message)
                        } ?: UiText.StringResource(R.string.common_error_message))
                    },
                    onSuccess = { newArticles ->
                        when (oldState) {
                            is ArticlesState.Loading,
                            is ArticlesState.Error ->
                                ArticlesState.Success(
                                    items = newArticles,
                                    currentPage = page,
                                    isLoadingMore = false,
                                    canLoadMore = newArticles.isNotEmpty(),
                                )

                            is ArticlesState.Success ->
                                ArticlesState.Success(
                                    items = if (oldState.isRefreshing) newArticles
                                    else oldState.items + newArticles,
                                    canLoadMore = newArticles.isNotEmpty(),
                                    currentPage = page,
                                    isLoadingMore = false,
                                )
                        }
                    }
                )
            }
        }
    }

    fun onEvent(event: ArticlesState.Companion.ArticlesEvent) {
        when (event) {
            is ArticlesState.Companion.ArticlesEvent.OnArticleSelected -> {
                viewModelScope.launch {
                    _eventChannel.send(event)
                }
            }

            ArticlesState.Companion.ArticlesEvent.OnLoadMore -> {
                val currentState = _state.value
                if (currentState is ArticlesState.Success
                    && currentState.canLoadMore && !currentState.isLoadingMore
                ) {
                    viewModelScope.launch {
                        loadArticles(currentState.currentPage + 1)
                    }
                }
            }

            ArticlesState.Companion.ArticlesEvent.OnRefresh -> {
                _state.update {
                    when (it) {
                        is ArticlesState.Loading,
                        is ArticlesState.Error -> ArticlesState.Loading

                        is ArticlesState.Success -> it.copy(refresh = true)
                    }
                }
                viewModelScope.launch {
                    loadArticles()
                }
            }
        }
    }
}