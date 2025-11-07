package com.kreggscode.russianalphabets.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.russianalphabets.data.api.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _scannedText = MutableStateFlow("")
    val scannedText: StateFlow<String> = _scannedText.asStateFlow()
    
    private val _translation = MutableStateFlow("")
    val translation: StateFlow<String> = _translation.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // Simulate scanning for demo purposes
    fun simulateScan() {
        val sampleObjects = listOf(
            "Book", "Phone", "Cup", "Table", "Chair", 
            "Window", "Door", "Computer", "Pen", "Notebook"
        )
        
        val randomObject = sampleObjects.random()
        _scannedText.value = randomObject
        
        viewModelScope.launch {
            _isLoading.value = true
            
            val result = aiService.translateToRussian(randomObject)
            
            result.onSuccess { russianTranslation ->
                _translation.value = russianTranslation
            }.onFailure {
                _translation.value = "Translation unavailable"
            }
            
            _isLoading.value = false
        }
    }
}
