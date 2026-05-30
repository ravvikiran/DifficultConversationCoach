package com.cleartalk.app.data.repository

import com.cleartalk.app.data.local.ConversationDao
import com.cleartalk.app.data.local.entity.SavedConversation
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConversationRepository @Inject constructor(
    private val conversationDao: ConversationDao
) {

    fun getAllConversations(): Flow<List<SavedConversation>> {
        return conversationDao.getAllConversations()
    }

    suspend fun getConversationById(id: Long): SavedConversation? {
        return conversationDao.getConversationById(id)
    }

    suspend fun saveConversation(conversation: SavedConversation): Long {
        return conversationDao.insertConversation(conversation)
    }

    suspend fun deleteConversation(conversation: SavedConversation) {
        conversationDao.deleteConversation(conversation)
    }

    suspend fun deleteConversationById(id: Long) {
        conversationDao.deleteConversationById(id)
    }

    fun getConversationCount(): Flow<Int> {
        return conversationDao.getConversationCount()
    }
}
