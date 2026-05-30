package com.cleartalk.app.engine

import com.cleartalk.app.model.ConversationScript
import com.cleartalk.app.model.ScenarioType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScriptEngine @Inject constructor() {

    fun generateScript(scenarioType: ScenarioType, inputs: Map<String, String>): ConversationScript {
        return when (scenarioType) {
            ScenarioType.SALARY_NEGOTIATION -> generateSalaryNegotiation(inputs)
            ScenarioType.GIVING_FEEDBACK -> generateGivingFeedback(inputs)
            ScenarioType.SAYING_NO -> generateSayingNo(inputs)
            ScenarioType.CONFRONTING_BEHAVIOUR -> generateConfrontingBehaviour(inputs)
            ScenarioType.ENDING_RELATIONSHIP -> generateEndingRelationship(inputs)
            ScenarioType.APOLOGISING -> generateApologising(inputs)
            ScenarioType.ASKING_FOR_HELP -> generateAskingForHelp(inputs)
        }
    }

    private fun generateSalaryNegotiation(inputs: Map<String, String>): ConversationScript {
        val currentSalary = inputs["currentSalary"] ?: ""
        val desiredSalary = inputs["desiredSalary"] ?: ""
        val years = inputs["yearsAtCompany"] ?: ""
        val achievement = inputs["strongestAchievement"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.SALARY_NEGOTIATION,
            opening = "I'd like to discuss my compensation. I've been with the company for $years years and I'm proud of what I've contributed. I appreciate you taking the time to have this conversation with me.",
            body = "My strongest contribution has been $achievement. Based on my research and the value I bring to the team, I believe a salary of $desiredSalary reflects my current role and impact. My current compensation is $currentSalary, and I feel the gap between that and my market value has grown as my responsibilities have expanded.",
            closing = "I'd love to find a number that works for both of us. I'm open to discussing this over time or exploring other forms of compensation if that helps. What are your thoughts?",
            frameworkName = "BATNA"
        )
    }

    private fun generateGivingFeedback(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val situation = inputs["situation"] ?: ""
        val behaviour = inputs["behaviour"] ?: ""
        val impact = inputs["impact"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.GIVING_FEEDBACK,
            opening = "$personName, I'd like to share some feedback with you. I value our working relationship and I'm bringing this up because I want us to keep working well together.",
            body = "During $situation, I noticed that $behaviour. The impact of this was $impact. I want to be clear that I'm not questioning your intentions — I'm sharing how the situation landed from my perspective.",
            closing = "I'd like to hear your perspective on this. How did you see the situation? And is there anything I can do to support you going forward?",
            frameworkName = "SBI"
        )
    }

    private fun generateSayingNo(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val relationship = inputs["relationship"] ?: ""
        val whatTheyAsked = inputs["whatTheyAsked"] ?: ""
        val whyYouCantOrWont = inputs["whyYouCantOrWont"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.SAYING_NO,
            opening = "$personName, thank you for thinking of me. I've given this real thought because our $relationship matters to me.",
            body = "I feel stretched when I take on more than I can do well. Regarding $whatTheyAsked — I need to say no this time. The reason is $whyYouCantOrWont. I want to be honest with you rather than overcommit and let you down.",
            closing = "I hope you understand, and I don't want this to affect our relationship. If there's a smaller way I can help, or if the timing changes in the future, I'm open to revisiting this.",
            frameworkName = "I feel / I need / I request"
        )
    }

    private fun generateConfrontingBehaviour(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val context = inputs["context"] ?: ""
        val observedBehaviour = inputs["observedBehaviour"] ?: ""
        val impactOnYou = inputs["impactOnYou"] ?: ""
        val desiredChange = inputs["desiredChange"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.CONFRONTING_BEHAVIOUR,
            opening = "$personName, there's something I'd like to talk about. I want to be direct because I respect you and I think this is worth addressing.",
            body = "In the context of $context, I've observed that $observedBehaviour. The impact this has on me is $impactOnYou. What I'd like going forward is $desiredChange. I'm not trying to attack you — I'm trying to find a way for us to work better together.",
            closing = "I'd like to hear how you see this. Is there something I'm missing, or something I could be doing differently too? Let's figure this out together.",
            frameworkName = "COIN"
        )
    }

    private fun generateEndingRelationship(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val relationship = inputs["relationship"] ?: ""
        val reasonForEnding = inputs["reasonForEnding"] ?: ""
        val whatYouAppreciate = inputs["whatYouAppreciate"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.ENDING_RELATIONSHIP,
            opening = "$personName, I need to have an honest conversation with you. This isn't easy for me to say, and I want you to know I've thought about this carefully.",
            body = "I feel that our $relationship has reached a point where $reasonForEnding. I need to be honest about where I am, even though it's hard. I want you to know that $whatYouAppreciate — that's real, and it matters to me.",
            closing = "I'm not asking for this to be easy or painless. I just want to be respectful and honest with you. I wish you well, and I hope in time you can understand my decision.",
            frameworkName = "I feel / I need / I request"
        )
    }

    private fun generateApologising(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val whatHappened = inputs["whatHappened"] ?: ""
        val howItAffectedThem = inputs["howItAffectedThem"] ?: ""
        val whatYoullDoDifferently = inputs["whatYoullDoDifferently"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.APOLOGISING,
            opening = "$personName, I owe you an apology. I've been thinking about what happened and I want to take responsibility.",
            body = "I acknowledge that $whatHappened. I understand that this affected you by $howItAffectedThem. That was not okay, and I take full responsibility for my part in it. There's no excuse for how my actions impacted you.",
            closing = "Going forward, $whatYoullDoDifferently. I know words alone don't fix things, so I want to show you through my actions. Is there anything else you need from me right now?",
            frameworkName = "Acknowledge → Take Responsibility → Make Amends"
        )
    }

    private fun generateAskingForHelp(inputs: Map<String, String>): ConversationScript {
        val personName = inputs["personName"] ?: ""
        val whatYouNeed = inputs["whatYouNeed"] ?: ""
        val whyYouNeedIt = inputs["whyYouNeedIt"] ?: ""
        val whatYouCanOffer = inputs["whatYouCanOffer"] ?: ""

        return ConversationScript(
            scenarioType = ScenarioType.ASKING_FOR_HELP,
            opening = "$personName, I'd like to ask for your help with something. I know your time is valuable, so I want to be upfront about what I need.",
            body = "Specifically, I need help with $whatYouNeed. The reason this matters is $whyYouNeedIt. I wouldn't ask if I didn't think you were the right person for this. In return, I can offer $whatYouCanOffer.",
            closing = "I completely understand if this doesn't work for you — no pressure at all. But if you're open to it, I'd be really grateful. What do you think?",
            frameworkName = "BATNA-lite"
        )
    }
}
