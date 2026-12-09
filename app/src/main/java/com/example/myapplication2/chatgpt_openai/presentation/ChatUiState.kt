package com.example.myapplication2.chatgpt_openai.presentation

data class ChatUiState(
    val question: String = "",
    val answer: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)