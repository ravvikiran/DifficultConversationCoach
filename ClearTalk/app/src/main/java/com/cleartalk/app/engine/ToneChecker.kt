package com.cleartalk.app.engine

import com.cleartalk.app.model.ToneIssue
import com.cleartalk.app.model.ToneIssueType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ToneChecker @Inject constructor() {

    private val aggressivePatterns = listOf(
        PatternReplacement("you always", ToneIssueType.AGGRESSIVE, "I've noticed that sometimes"),
        PatternReplacement("you never", ToneIssueType.AGGRESSIVE, "I've noticed it's rare when"),
        PatternReplacement("this is your fault", ToneIssueType.AGGRESSIVE, "I think there was a miscommunication"),
        PatternReplacement("you should", ToneIssueType.AGGRESSIVE, "one option might be"),
        PatternReplacement("you need to", ToneIssueType.AGGRESSIVE, "it would help if"),
        PatternReplacement("you must", ToneIssueType.AGGRESSIVE, "I'd appreciate it if"),
        PatternReplacement("you can't", ToneIssueType.AGGRESSIVE, "it might be difficult to"),
        PatternReplacement("that's wrong", ToneIssueType.AGGRESSIVE, "I see it differently"),
        PatternReplacement("you don't understand", ToneIssueType.AGGRESSIVE, "let me try to explain differently"),
        PatternReplacement("you're wrong", ToneIssueType.AGGRESSIVE, "I have a different perspective"),
        PatternReplacement("obviously", ToneIssueType.AGGRESSIVE, "from my perspective"),
        PatternReplacement("clearly you", ToneIssueType.AGGRESSIVE, "it seems like")
    )

    private val passivePatterns = listOf(
        PatternReplacement("i'm sorry but", ToneIssueType.PASSIVE, "I want to share that"),
        PatternReplacement("i just wanted to", ToneIssueType.PASSIVE, "I'd like to"),
        PatternReplacement("maybe", ToneIssueType.PASSIVE, "I think"),
        PatternReplacement("kind of", ToneIssueType.PASSIVE, "[remove or be specific]"),
        PatternReplacement("i guess", ToneIssueType.PASSIVE, "I believe"),
        PatternReplacement("if that's okay", ToneIssueType.PASSIVE, "[state your need directly]"),
        PatternReplacement("sorry to bother you", ToneIssueType.PASSIVE, "I'd like a moment of your time"),
        PatternReplacement("this might be a bad idea but", ToneIssueType.PASSIVE, "here's a thought:"),
        PatternReplacement("i don't know if this matters but", ToneIssueType.PASSIVE, "I want to raise something:"),
        PatternReplacement("it's not a big deal but", ToneIssueType.PASSIVE, "this is important to me:"),
        PatternReplacement("i was just wondering", ToneIssueType.PASSIVE, "I'd like to know"),
        PatternReplacement("does that make sense", ToneIssueType.PASSIVE, "what are your thoughts on this")
    )

    fun checkTone(text: String): List<ToneIssue> {
        val issues = mutableListOf<ToneIssue>()
        val lowerText = text.lowercase()

        for (pattern in aggressivePatterns) {
            if (containsPhrase(lowerText, pattern.phrase)) {
                issues.add(
                    ToneIssue(
                        originalPhrase = pattern.phrase,
                        issueType = pattern.type,
                        suggestedReplacement = pattern.replacement
                    )
                )
            }
        }

        for (pattern in passivePatterns) {
            if (containsPhrase(lowerText, pattern.phrase)) {
                issues.add(
                    ToneIssue(
                        originalPhrase = pattern.phrase,
                        issueType = pattern.type,
                        suggestedReplacement = pattern.replacement
                    )
                )
            }
        }

        return issues
    }

    /**
     * Check if text contains the phrase respecting word boundaries.
     * Prevents false positives like "maybe" matching inside "maybeline".
     */
    private fun containsPhrase(text: String, phrase: String): Boolean {
        val index = text.indexOf(phrase)
        if (index == -1) return false

        val endIndex = index + phrase.length
        val startOk = index == 0 || !text[index - 1].isLetterOrDigit()
        val endOk = endIndex == text.length || !text[endIndex].isLetterOrDigit()

        return startOk && endOk
    }

    private data class PatternReplacement(
        val phrase: String,
        val type: ToneIssueType,
        val replacement: String
    )
}
