package com.kreggscode.russianalphabets.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.russianalphabets.data.api.PollinationsAIService
import com.kreggscode.russianalphabets.data.model.ChatMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    fun sendMessage(content: String) {
        val userMessage = ChatMessage(role = "user", content = content)
        _messages.value = _messages.value + userMessage
        
        viewModelScope.launch {
            _isLoading.value = true
            
            val result = aiService.generateText(
                prompt = content,
                conversationHistory = _messages.value.takeLast(5)
            )
            
            result.onSuccess { response ->
                val assistantMessage = ChatMessage(role = "assistant", content = response)
                _messages.value = _messages.value + assistantMessage
            }.onFailure { error ->
                val errorMessage = ChatMessage(
                    role = "assistant",
                    content = "Sorry, I'm having trouble connecting right now. Please check your internet connection and try again. Error: ${error.message}"
                )
                _messages.value = _messages.value + errorMessage
            }
            
            _isLoading.value = false
        }
    }
    
    fun clearMessages() {
        _messages.value = emptyList()
    }
}
