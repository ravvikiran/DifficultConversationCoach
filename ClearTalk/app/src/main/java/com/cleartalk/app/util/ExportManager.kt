package com.cleartalk.app.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.cleartalk.app.data.local.entity.SavedConversation
import com.cleartalk.app.model.ConversationScoreEntry
import com.cleartalk.app.model.UserProgress
import com.google.gson.GsonBuilder
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages exporting conversation data and scores to files,
 * and sharing them via email or other apps.
 * No backend server required — everything is file-based and uses Android intents.
 */
@Singleton
class ExportManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val gson = GsonBuilder().setPrettyPrinting().create()

    /**
     * Export all conversations and scores to a JSON file.
     * Returns the file for sharing.
     * @throws IOException if file writing fails
     */
    fun exportToFile(
        conversations: List<SavedConversation>,
        userName: String
    ): File {
        val progress = buildUserProgress(conversations, userName)
        val json = gson.toJson(progress)

        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            .format(Date())
        val fileName = "cleartalk_progress_${timestamp}.json"

        val exportDir = File(context.filesDir, "exports")
        if (!exportDir.exists() && !exportDir.mkdirs()) {
            throw java.io.IOException("Failed to create export directory: ${exportDir.absolutePath}")
        }

        val file = File(exportDir, fileName)
        file.bufferedWriter().use { writer ->
            writer.write(json)
        }

        return file
    }

    /**
     * Export a single conversation to a readable text file.
     */
    fun exportConversationToText(conversation: SavedConversation): File {
        val sb = StringBuilder()
        sb.appendLine("═══════════════════════════════════════")
        sb.appendLine("  ClearTalk - Conversation Preparation")
        sb.appendLine("═══════════════════════════════════════")
        sb.appendLine()
        sb.appendLine("Title: ${conversation.title}")
        sb.appendLine("Scenario: ${conversation.scenarioType.replace("_", " ")}")
        sb.appendLine("ID: ${conversation.uuid}")
        sb.appendLine("Prepared: ${DateUtils.formatTimestampWithTime(conversation.createdAt)}")
        sb.appendLine()
        sb.appendLine("───── Scores ─────")
        sb.appendLine("Overall: ${conversation.overallScore}/100")
        sb.appendLine("Completeness: ${conversation.completenessScore}/100")
        sb.appendLine("Tone: ${conversation.toneScore}/100")
        sb.appendLine("Rehearsal: ${conversation.rehearsalScore}/100")
        sb.appendLine()
        sb.appendLine("───── Script ─────")

        try {
            val script = gson.fromJson(
                conversation.scriptContent,
                com.cleartalk.app.model.ConversationScript::class.java
            )
            sb.appendLine()
            sb.appendLine("[Opening]")
            sb.appendLine(script.opening)
            sb.appendLine()
            sb.appendLine("[Main Body]")
            sb.appendLine(script.body)
            sb.appendLine()
            sb.appendLine("[Closing]")
            sb.appendLine(script.closing)
        } catch (e: Exception) {
            sb.appendLine(conversation.scriptContent)
        }

        sb.appendLine()
        sb.appendLine("═══════════════════════════════════════")
        sb.appendLine("Exported from ClearTalk App")

        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            .format(Date())
        val safeTitle = conversation.title.replace(Regex("[^a-zA-Z0-9]"), "_").take(20)
        val fileName = "cleartalk_${safeTitle}_${timestamp}.txt"

        val exportDir = File(context.filesDir, "exports")
        if (!exportDir.exists() && !exportDir.mkdirs()) {
            throw java.io.IOException("Failed to create export directory: ${exportDir.absolutePath}")
        }

        val file = File(exportDir, fileName)
        file.bufferedWriter().use { writer ->
            writer.write(sb.toString())
        }

        return file
    }

    /**
     * Get a shareable URI for a file using FileProvider.
     */
    fun getShareableUri(file: File): Uri {
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }

    /**
     * Create an email sharing intent with the exported file attached.
     */
    fun createEmailShareIntent(
        file: File,
        subject: String = "My ClearTalk Progress",
        body: String = "Here's my conversation preparation progress from ClearTalk."
    ): Intent {
        val uri = getShareableUri(file)

        return Intent(Intent.ACTION_SEND).apply {
            type = if (file.extension == "json") "application/json" else "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }

    /**
     * Create a general share intent (works with any app that accepts files).
     */
    fun createShareIntent(
        file: File,
        title: String = "Share ClearTalk Progress"
    ): Intent {
        val uri = getShareableUri(file)

        return Intent(Intent.ACTION_SEND).apply {
            type = if (file.extension == "json") "application/json" else "text/plain"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }

    /**
     * Create a plain text share intent (no file attachment, just text content).
     * Useful for quick sharing to messaging apps.
     */
    fun createTextShareIntent(conversation: SavedConversation): Intent {
        val sb = StringBuilder()
        sb.appendLine("🎯 ClearTalk - ${conversation.title}")
        sb.appendLine("Scenario: ${conversation.scenarioType.replace("_", " ")}")
        sb.appendLine("Score: ${conversation.overallScore}/100")
        sb.appendLine()

        try {
            val script = gson.fromJson(
                conversation.scriptContent,
                com.cleartalk.app.model.ConversationScript::class.java
            )
            sb.appendLine("📝 My Script:")
            sb.appendLine(script.fullScript)
        } catch (e: Exception) {
            sb.appendLine(conversation.scriptContent)
        }

        sb.appendLine()
        sb.appendLine("— Prepared with ClearTalk")

        return Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "ClearTalk: ${conversation.title}")
            putExtra(Intent.EXTRA_TEXT, sb.toString())
        }
    }

    /**
     * Build the UserProgress data structure for export.
     */
    private fun buildUserProgress(
        conversations: List<SavedConversation>,
        userName: String
    ): UserProgress {
        val entries = conversations.map { conv ->
            ConversationScoreEntry(
                conversationId = conv.uuid,
                title = conv.title,
                scenarioType = conv.scenarioType,
                overallScore = conv.overallScore,
                completenessScore = conv.completenessScore,
                toneScore = conv.toneScore,
                rehearsalScore = conv.rehearsalScore,
                preparedAt = conv.createdAt
            )
        }

        val avgScore = if (entries.isNotEmpty()) {
            entries.map { it.overallScore }.average().toInt()
        } else 0

        return UserProgress(
            uniqueId = UUID.randomUUID().toString(),
            userName = userName,
            totalConversationsPrepared = conversations.size,
            averageScore = avgScore,
            conversationScores = entries,
            exportedAt = System.currentTimeMillis()
        )
    }

    /**
     * Clean up old export files (older than 7 days).
     * Runs silently — failures are non-critical.
     */
    fun cleanupOldExports() {
        try {
            val exportDir = File(context.filesDir, "exports")
            if (!exportDir.exists()) return

            val sevenDaysAgo = System.currentTimeMillis() - (7L * 24 * 60 * 60 * 1000)
            exportDir.listFiles()?.forEach { file ->
                if (file.isFile && file.lastModified() < sevenDaysAgo) {
                    file.delete()
                }
            }
        } catch (_: SecurityException) {
            // Silently ignore — cleanup is best-effort
        }
    }
}
