package com.cleartalk.app.engine

import com.cleartalk.app.model.ConversationScore
import com.cleartalk.app.model.ScoreBreakdown
import com.cleartalk.app.model.ScenarioType
import com.cleartalk.app.model.ToneIssue
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Rule-based scoring engine that evaluates how well a user has prepared
 * for their difficult conversation. No AI — purely based on completeness
 * and quality metrics.
 */
@Singleton
class ScoringEngine @Inject constructor() {

    /**
     * Calculate the overall preparation score.
     *
     * @param scenarioType The type of scenario being prepared
     * @param inputs The user's context inputs
     * @param toneIssues Tone issues found in the script (fewer = better)
     * @param rehearsalStepsCompleted How many rehearsal steps the user went through
     * @param totalRehearsalSteps Total available rehearsal steps
     */
    fun calculateScore(
        scenarioType: ScenarioType,
        inputs: Map<String, String>,
        toneIssues: List<ToneIssue>,
        rehearsalStepsCompleted: Int,
        totalRehearsalSteps: Int
    ): ConversationScore {
        val totalFields = getExpectedFieldCount(scenarioType)
        val filledFields = inputs.count { it.value.isNotBlank() }
        val completenessScore = calculateCompletenessScore(filledFields, totalFields, inputs)
        val toneScore = calculateToneScore(toneIssues)
        val rehearsalScore = calculateRehearsalScore(rehearsalStepsCompleted, totalRehearsalSteps)

        // Weighted average: completeness 40%, tone 30%, rehearsal 30%
        val overallScore = (
            (completenessScore * 0.4) +
            (toneScore * 0.3) +
            (rehearsalScore * 0.3)
        ).toInt().coerceIn(0, 100)

        return ConversationScore(
            overallScore = overallScore,
            completenessScore = completenessScore,
            toneScore = toneScore,
            rehearsalScore = rehearsalScore,
            breakdown = ScoreBreakdown(
                fieldsCompleted = filledFields,
                totalFields = totalFields,
                toneIssuesFound = toneIssues.size,
                rehearsalStepsCompleted = rehearsalStepsCompleted,
                totalRehearsalSteps = totalRehearsalSteps
            )
        )
    }

    /**
     * Completeness score based on:
     * - Whether all fields are filled (base score)
     * - Quality bonus for longer, more thoughtful responses
     */
    private fun calculateCompletenessScore(
        filledFields: Int,
        totalFields: Int,
        inputs: Map<String, String>
    ): Int {
        if (totalFields == 0) return 100

        // Base: percentage of fields filled
        val baseScore = (filledFields.toFloat() / totalFields * 70).toInt()

        // Quality bonus: reward longer, more detailed inputs (up to 30 points)
        val nonBlankValues = inputs.values.filter { it.isNotBlank() }
        val avgLength = if (nonBlankValues.isNotEmpty()) {
            nonBlankValues.map { it.length }.average()
        } else 0.0

        val qualityBonus = when {
            avgLength >= 50 -> 30  // Detailed responses
            avgLength >= 30 -> 20  // Good responses
            avgLength >= 15 -> 10  // Brief responses
            else -> 0              // Very short
        }

        return (baseScore + qualityBonus).coerceIn(0, 100)
    }

    /**
     * Tone score: starts at 100, deducted for each issue found.
     * Aggressive issues cost more than passive ones.
     */
    private fun calculateToneScore(toneIssues: List<ToneIssue>): Int {
        if (toneIssues.isEmpty()) return 100

        var score = 100
        for (issue in toneIssues) {
            score -= when (issue.issueType) {
                com.cleartalk.app.model.ToneIssueType.AGGRESSIVE -> 15
                com.cleartalk.app.model.ToneIssueType.PASSIVE -> 8
            }
        }
        return score.coerceIn(0, 100)
    }

    /**
     * Rehearsal score: percentage of steps completed.
     * Completing all steps = 100.
     */
    private fun calculateRehearsalScore(completed: Int, total: Int): Int {
        if (total == 0) return 0
        return ((completed.toFloat() / total) * 100).toInt().coerceIn(0, 100)
    }

    private fun getExpectedFieldCount(scenarioType: ScenarioType): Int {
        return when (scenarioType) {
            ScenarioType.SALARY_NEGOTIATION -> 4
            ScenarioType.GIVING_FEEDBACK -> 4
            ScenarioType.SAYING_NO -> 4
            ScenarioType.CONFRONTING_BEHAVIOUR -> 5
            ScenarioType.ENDING_RELATIONSHIP -> 4
            ScenarioType.APOLOGISING -> 4
            ScenarioType.ASKING_FOR_HELP -> 4
        }
    }

    /**
     * Get a human-readable label for the score.
     */
    fun getScoreLabel(score: Int): String {
        return when {
            score >= 90 -> "Excellent"
            score >= 75 -> "Well Prepared"
            score >= 60 -> "Good Start"
            score >= 40 -> "Needs More Work"
            else -> "Just Getting Started"
        }
    }

    /**
     * Get an emoji representation of the score.
     */
    fun getScoreEmoji(score: Int): String {
        return when {
            score >= 90 -> "🌟"
            score >= 75 -> "💪"
            score >= 60 -> "👍"
            score >= 40 -> "📝"
            else -> "🌱"
        }
    }
}
