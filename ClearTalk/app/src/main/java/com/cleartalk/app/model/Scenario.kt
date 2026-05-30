package com.cleartalk.app.model

enum class ScenarioType {
    SALARY_NEGOTIATION,
    GIVING_FEEDBACK,
    SAYING_NO,
    CONFRONTING_BEHAVIOUR,
    ENDING_RELATIONSHIP,
    APOLOGISING,
    ASKING_FOR_HELP
}

data class Scenario(
    val type: ScenarioType,
    val title: String,
    val description: String,
    val framework: String,
    val fields: List<ScenarioField>,
    val icon: String
)

data class ScenarioField(
    val key: String,
    val label: String,
    val hint: String,
    val isMultiLine: Boolean = false
)

object ScenarioLibrary {
    val scenarios = listOf(
        Scenario(
            type = ScenarioType.SALARY_NEGOTIATION,
            title = "Salary Negotiation",
            description = "Ask for a raise or negotiate a new offer with confidence.",
            framework = "BATNA (Best Alternative to a Negotiated Agreement)",
            icon = "💰",
            fields = listOf(
                ScenarioField("currentSalary", "Current Salary", "e.g. \$75,000"),
                ScenarioField("desiredSalary", "Desired Salary", "e.g. \$90,000"),
                ScenarioField("yearsAtCompany", "Years at Company", "e.g. 3"),
                ScenarioField("strongestAchievement", "Strongest Achievement", "What's your biggest win?", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.GIVING_FEEDBACK,
            title = "Giving Feedback",
            description = "Deliver constructive feedback clearly and kindly.",
            framework = "SBI (Situation-Behaviour-Impact)",
            icon = "💬",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who are you giving feedback to?"),
                ScenarioField("situation", "Situation", "When and where did it happen?", isMultiLine = true),
                ScenarioField("behaviour", "Behaviour", "What specifically did they do?", isMultiLine = true),
                ScenarioField("impact", "Impact", "How did it affect you or the team?", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.SAYING_NO,
            title = "Saying No",
            description = "Set boundaries without guilt or aggression.",
            framework = "I feel / I need / I request",
            icon = "🚫",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who are you saying no to?"),
                ScenarioField("relationship", "Relationship", "e.g. colleague, friend, family member"),
                ScenarioField("whatTheyAsked", "What They Asked", "What are they requesting?", isMultiLine = true),
                ScenarioField("whyYouCantOrWont", "Why You Can't/Won't", "Your reason for declining", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.CONFRONTING_BEHAVIOUR,
            title = "Confronting Behaviour",
            description = "Address someone's behaviour directly and constructively.",
            framework = "COIN (Context-Observation-Impact-Next steps)",
            icon = "⚡",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who are you confronting?"),
                ScenarioField("context", "Context", "When/where does this happen?", isMultiLine = true),
                ScenarioField("observedBehaviour", "Observed Behaviour", "What specifically do they do?", isMultiLine = true),
                ScenarioField("impactOnYou", "Impact on You", "How does it affect you?", isMultiLine = true),
                ScenarioField("desiredChange", "Desired Change", "What would you like instead?", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.ENDING_RELATIONSHIP,
            title = "Ending a Relationship",
            description = "End a personal or professional relationship with respect.",
            framework = "I feel / I need / I request",
            icon = "💔",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who is this conversation with?"),
                ScenarioField("relationship", "Relationship", "e.g. partner, friend, business partner"),
                ScenarioField("reasonForEnding", "Reason for Ending", "Why are you ending this?", isMultiLine = true),
                ScenarioField("whatYouAppreciate", "What You Appreciate", "What do you value about them?", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.APOLOGISING,
            title = "Apologising",
            description = "Offer a genuine, meaningful apology.",
            framework = "Acknowledge → Take Responsibility → Make Amends",
            icon = "🙏",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who are you apologising to?"),
                ScenarioField("whatHappened", "What Happened", "What did you do?", isMultiLine = true),
                ScenarioField("howItAffectedThem", "How It Affected Them", "How did it impact them?", isMultiLine = true),
                ScenarioField("whatYoullDoDifferently", "What You'll Do Differently", "How will you change?", isMultiLine = true)
            )
        ),
        Scenario(
            type = ScenarioType.ASKING_FOR_HELP,
            title = "Asking for Help",
            description = "Ask for support without feeling like a burden.",
            framework = "BATNA-lite (Be clear, Acknowledge, Thank, Negotiate, Appreciate)",
            icon = "🤝",
            fields = listOf(
                ScenarioField("personName", "Person's Name", "Who are you asking?"),
                ScenarioField("whatYouNeed", "What You Need", "What specific help do you need?", isMultiLine = true),
                ScenarioField("whyYouNeedIt", "Why You Need It", "Why is this important?", isMultiLine = true),
                ScenarioField("whatYouCanOffer", "What You Can Offer", "What can you give in return?", isMultiLine = true)
            )
        )
    )

    fun getScenario(type: ScenarioType): Scenario {
        return scenarios.first { it.type == type }
    }
}
