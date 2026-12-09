package com.example.myapplication2.claude.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChatMessage(val role: String, val content: String)
@Serializable
data class ClaudeRequest(
    val model: String,
    @SerialName("max_tokens") val maxTokens: Int,
    val messages: List<ChatMessage>,
    val system: String? = null
)

@Serializable
data class ContentBlock(val type: String, val text: String? = null)

@Serializable
data class ClaudeResponse(val content: List<ContentBlock>)