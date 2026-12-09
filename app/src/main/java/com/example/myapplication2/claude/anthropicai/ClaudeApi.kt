package com.example.myapplication2.claude.anthropicai

import com.example.myapplication2.claude.data.ChatMessage
import com.example.myapplication2.claude.data.ClaudeRequest
import com.example.myapplication2.claude.data.ClaudeResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class ClaudeApi(private val apiKey: String) {

    private val client = OkHttpClient.Builder()
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    private val json = Json { ignoreUnknownKeys = true }

    suspend fun send(messages: List<ChatMessage>): String = withContext(Dispatchers.IO) {
        val payload = ClaudeRequest(
            model = "claude-haiku-5-5",   // cheap and fast for practice
            maxTokens = 1024,
            messages = messages,
            system = "You are a concise assistant inside an Android practice app."
        )

        val request = Request.Builder()
            .url("https://api.anthropic.com/v1/messages")
            .header("x-api-key", apiKey)
            .header("anthropic-version", "2023-06-01")
            .post(json.encodeToString(payload).toRequestBody("application/json".toMediaType()))
            .build()

        client.newCall(request).execute().use { resp ->
            val raw = resp.body?.string().orEmpty()
            if (!resp.isSuccessful) error("HTTP ${resp.code}: $raw")

            json.decodeFromString<ClaudeResponse>(raw)
                .content
                .filter { it.type == "text" }
                .joinToString("") { it.text.orEmpty() }
        }
    }
}