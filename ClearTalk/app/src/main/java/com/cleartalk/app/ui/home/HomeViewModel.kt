package com.cleartalk.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleartalk.app.data.repository.ConversationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ConversationRepository
) : ViewModel() {

    val savedCount: StateFlow<Int> = repository.getConversationCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val averageScore: StateFlow<Int> = repository.getAllConversations().map { conversations ->
        if (conversations.isEmpty()) 0
        else conversations.map { it.overallScore }.average().toInt()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}
