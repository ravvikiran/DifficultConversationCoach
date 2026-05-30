package com.cleartalk.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "saved_conversations")
data class SavedConversation(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val uuid: String = UUID.randomUUID().toString(),
    val title: String,
    val scenarioType: String,
    val scriptContent: String,
    val userInputs: String,
    val overallScore: Int = 0,
    val completenessScore: Int = 0,
    val toneScore: Int = 0,
    val rehearsalScore: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
