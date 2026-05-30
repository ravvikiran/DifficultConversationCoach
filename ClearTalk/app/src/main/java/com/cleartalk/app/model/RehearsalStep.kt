package com.cleartalk.app.model

data class RehearsalStep(
    val responseType: ResponseType,
    val otherPersonSays: String,
    val tip: String
)

enum class ResponseType {
    DEFENSIVE,
    DISMISSIVE,
    EMOTIONAL,
    COOPERATIVE
}
