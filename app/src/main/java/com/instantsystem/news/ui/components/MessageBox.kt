package com.instantsystem.news.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.instantsystem.news.utils.UiText

enum class MessageType {
    INFO,
    ERROR,
    WARNING,
    DEFAULT
}

@Composable
fun MessageBox(
    message: UiText,
    messageType: MessageType = MessageType.DEFAULT
) {
    Card {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .aspectRatio(1f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                message.asString(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}