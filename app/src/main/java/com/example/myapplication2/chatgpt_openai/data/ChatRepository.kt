package com.example.myapplication2.chatgpt_openai.data

import com.example.myapplication2.chatgpt_openai.openai.OpenAIService

class ChatRepository(
    private val openAIService: OpenAIService
) {

    suspend fun sendMessage(message: String): String {

        return openAIService.sendMessage(message)

    }
}