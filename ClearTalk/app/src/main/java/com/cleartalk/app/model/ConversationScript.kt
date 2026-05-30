package com.cleartalk.app.model

data class ConversationScript(
    val scenarioType: ScenarioType,
    val opening: String,
    val body: String,
    val closing: String,
    val frameworkName: String
) {
    val fullScript: String
        get() = "$opening\n\n$body\n\n$closing"
}
