package com.instantsystem.news.list.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.instantsystem.news.list.domain.usecase.GetArticlesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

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


    private suspend fun loadArticles(page: Int = 1) {
        _state.update {
            when (it) {
                is ArticlesState.Loading -> it
                is ArticlesState.Error -> ArticlesState.Loading
                is ArticlesState.Success -> it.copy(loadingMore = true)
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
                        ArticlesState.Error(message = it.message ?: "An unexpected error occurred")
                    },
                    onSuccess = { newArticles ->
                        when (oldState) {
                            is ArticlesState.Loading,
                            is ArticlesState.Error ->
                                ArticlesState.Success(
                                    articles = newArticles,
                                    currentPage = page,
                                    loadingMore = false,
                                )

                            is ArticlesState.Success ->
                                ArticlesState.Success(
                                    articles = oldState.articles + newArticles,
                                    canLoadMore = newArticles.isNotEmpty(),
                                    currentPage = page,
                                    loadingMore = false,
                                )
                        }
                    }
                )
            }
        }
    }
}