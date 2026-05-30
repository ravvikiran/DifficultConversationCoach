package com.cleartalk.app.model

data class ToneIssue(
    val originalPhrase: String,
    val issueType: ToneIssueType,
    val suggestedReplacement: String
)

enum class ToneIssueType {
    AGGRESSIVE,
    PASSIVE
}
