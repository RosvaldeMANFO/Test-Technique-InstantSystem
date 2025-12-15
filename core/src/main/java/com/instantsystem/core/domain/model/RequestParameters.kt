package com.instantsystem.core.domain.model

data class RequestParameters(
    val page: Int,
    val language: String,
    val sortingOrder: SortingOrder = SortingOrder.PUBLISHED_AT
)