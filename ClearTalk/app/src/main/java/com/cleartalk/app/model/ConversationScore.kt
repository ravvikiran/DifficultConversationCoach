package com.cleartalk.app.model

/**
 * Represents the score/progress for a conversation preparation.
 * Scores are calculated based on completeness and quality of preparation.
 */
data class ConversationScore(
    val overallScore: Int,          // 0-100
    val completenessScore: Int,     // How fully the user filled in context (0-100)
    val toneScore: Int,             // How clean the tone is (0-100)
    val rehearsalScore: Int,        // How many rehearsal steps completed (0-100)
    val breakdown: ScoreBreakdown
)

data class ScoreBreakdown(
    val fieldsCompleted: Int,
    val totalFields: Int,
    val toneIssuesFound: Int,
    val rehearsalStepsCompleted: Int,
    val totalRehearsalSteps: Int
)

/**
 * Represents exportable user progress data with a unique identifier.
 */
data class UserProgress(
    val uniqueId: String,           // UUID for this export
    val userName: String,           // User-provided display name
    val totalConversationsPrepared: Int,
    val averageScore: Int,
    val conversationScores: List<ConversationScoreEntry>,
    val exportedAt: Long
)

data class ConversationScoreEntry(
    val conversationId: String,     // UUID of the conversation
    val title: String,
    val scenarioType: String,
    val overallScore: Int,
    val completenessScore: Int,
    val toneScore: Int,
    val rehearsalScore: Int,
    val preparedAt: Long
)
