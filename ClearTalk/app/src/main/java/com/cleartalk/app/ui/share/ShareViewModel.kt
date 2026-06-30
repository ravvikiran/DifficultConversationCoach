package com.cleartalk.app.ui.share

import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleartalk.app.data.local.entity.SavedConversation
import com.cleartalk.app.data.repository.ConversationRepository
import com.cleartalk.app.util.ExportManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShareViewModel @Inject constructor(
    private val repository: ConversationRepository,
    private val exportManager: ExportManager
) : ViewModel() {

    private val _exportState = MutableStateFlow<ExportState>(ExportState.Idle)
    val exportState: StateFlow<ExportState> = _exportState.asStateFlow()

    private val _shareIntent = MutableStateFlow<Intent?>(null)
    val shareIntent: StateFlow<Intent?> = _shareIntent.asStateFlow()

    /**
     * Export all conversations and scores to a JSON file, then create a share intent.
     */
    fun exportAllProgress(userName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _exportState.value = ExportState.Exporting
            try {
                val conversations = repository.getAllConversations().first()
                if (conversations.isEmpty()) {
                    _exportState.value = ExportState.Error("No conversations to export.")
                    return@launch
                }

                val file = exportManager.exportToFile(conversations, userName)
                val intent = exportManager.createEmailShareIntent(
                    file = file,
                    subject = "ClearTalk Progress - $userName",
                    body = "Here's my conversation preparation progress from ClearTalk.\n\n" +
                        "Total conversations prepared: ${conversations.size}\n" +
                        "Average score: ${conversations.map { it.overallScore }.average().toInt()}/100"
                )
                _shareIntent.value = intent
                _exportState.value = ExportState.Success("Progress exported successfully!")
            } catch (e: Exception) {
                _exportState.value = ExportState.Error("Export failed: ${e.message}")
            }
        }
    }

    /**
     * Export a single conversation to a text file and share via email.
     */
    fun exportSingleConversation(conversation: SavedConversation) {
        viewModelScope.launch(Dispatchers.IO) {
            _exportState.value = ExportState.Exporting
            try {
                val file = exportManager.exportConversationToText(conversation)
                val intent = exportManager.createEmailShareIntent(
                    file = file,
                    subject = "ClearTalk: ${conversation.title}",
                    body = "Here's my prepared conversation script from ClearTalk.\n\n" +
                        "Scenario: ${conversation.scenarioType.replace("_", " ")}\n" +
                        "Score: ${conversation.overallScore}/100"
                )
                _shareIntent.value = intent
                _exportState.value = ExportState.Success("Conversation exported!")
            } catch (e: Exception) {
                _exportState.value = ExportState.Error("Export failed: ${e.message}")
            }
        }
    }

    /**
     * Share a conversation as plain text (no file attachment).
     */
    fun shareAsText(conversation: SavedConversation) {
        val intent = exportManager.createTextShareIntent(conversation)
        _shareIntent.value = intent
        _exportState.value = ExportState.Success("Ready to share!")
    }

    fun resetState() {
        _exportState.value = ExportState.Idle
        _shareIntent.value = null
    }

    fun clearIntent() {
        _shareIntent.value = null
    }

    init {
        viewModelScope.launch(Dispatchers.IO) {
            exportManager.cleanupOldExports()
        }
    }
}

sealed class ExportState {
    data object Idle : ExportState()
    data object Exporting : ExportState()
    data class Success(val message: String) : ExportState()
    data class Error(val message: String) : ExportState()
}
