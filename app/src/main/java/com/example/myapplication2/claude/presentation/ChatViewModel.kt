package com.example.myapplication2.claude.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication2.BuildConfig
import com.example.myapplication2.claude.anthropicai.ClaudeApi
import com.example.myapplication2.claude.data.ChatMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ChatViewModel: ViewModel() {
    private val api = ClaudeApi(BuildConfig.ANTHROPIC_API_KEY)

    private val _state = MutableStateFlow(ChatUiState())
    val state = _state.asStateFlow()

    fun send(text: String) {
        val history = _state.value.messages + ChatMessage("user", text)
        _state.value = ChatUiState(messages = history, isLoading = true)
        viewModelScope.launch {
            try {
                val reply = api.send(history)   // full history every time: API is stateless
                _state.update {
                    it.copy(messages = history + ChatMessage("assistant", reply), isLoading = false)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

}