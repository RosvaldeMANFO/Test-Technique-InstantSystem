package com.instantsystem.core.domain.model

import kotlinx.serialization.Serializable

@Serializable
sealed class RequestResponse(val status: String) {

    @Serializable
    data class ArticlesResponse(
        val totalResults: Int,
        val articles: List<Article>
    ) : RequestResponse(ResponseStatus.SUCCESS.value)

    @Serializable
    data class Error(
        val code: String,
        val message: String
    ) : RequestResponse(ResponseStatus.ERROR.value)

    companion object {
        enum class ResponseStatus(val value: String){
            SUCCESS("ok"),
            ERROR("error")
        }
    }
}