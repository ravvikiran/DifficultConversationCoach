package com.cleartalk.app.ui.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleartalk.app.data.local.entity.SavedConversation
import com.cleartalk.app.data.repository.ConversationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedViewModel @Inject constructor(
    private val repository: ConversationRepository
) : ViewModel() {

    val conversations: StateFlow<List<SavedConversation>> = repository.getAllConversations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun deleteConversation(conversation: SavedConversation) {
        viewModelScope.launch {
            repository.deleteConversation(conversation)
        }
    }
}
