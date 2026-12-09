package com.example.myapplication2.chatgpt_openai.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication2.chatgpt_openai.data.ChatRepository
import com.example.myapplication2.chatgpt_openai.openai.OpenAIService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel: ViewModel() {
    private val repository =
        ChatRepository(OpenAIService())

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()

    fun askQuestion(question: String) {

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    question = question,
                    isLoading = true,
                    error = null
                )
            }

            try {

                val result = repository.sendMessage(question)

                _uiState.update {
                    it.copy(
                        answer = result,
                        isLoading = false
                    )
                }

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
}