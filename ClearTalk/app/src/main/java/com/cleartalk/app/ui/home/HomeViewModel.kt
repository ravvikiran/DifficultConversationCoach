package com.cleartalk.app.ui.home

import androidx.lifecycle.ViewModel
import com.cleartalk.app.data.repository.ConversationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ConversationRepository
) : ViewModel() {

    val savedCount: Flow<Int> = repository.getConversationCount()

    val averageScore: Flow<Int> = repository.getAllConversations().map { conversations ->
        if (conversations.isEmpty()) 0
        else conversations.map { it.overallScore }.average().toInt()
    }
}
