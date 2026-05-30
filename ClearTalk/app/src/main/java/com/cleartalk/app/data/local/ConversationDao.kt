package com.cleartalk.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.cleartalk.app.data.local.entity.SavedConversation
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationDao {

    @Query("SELECT * FROM saved_conversations ORDER BY updatedAt DESC")
    fun getAllConversations(): Flow<List<SavedConversation>>

    @Query("SELECT * FROM saved_conversations WHERE id = :id")
    suspend fun getConversationById(id: Long): SavedConversation?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversation(conversation: SavedConversation): Long

    @Delete
    suspend fun deleteConversation(conversation: SavedConversation)

    @Query("DELETE FROM saved_conversations WHERE id = :id")
    suspend fun deleteConversationById(id: Long)

    @Query("SELECT COUNT(*) FROM saved_conversations")
    fun getConversationCount(): Flow<Int>
}
