package com.cleartalk.app.engine

import com.cleartalk.app.model.RehearsalStep
import com.cleartalk.app.model.ResponseType
import com.cleartalk.app.model.ScenarioType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RehearsalEngine @Inject constructor() {

    fun getRehearsalSteps(scenarioType: ScenarioType): List<RehearsalStep> {
        return when (scenarioType) {
            ScenarioType.SALARY_NEGOTIATION -> salaryNegotiationSteps()
            ScenarioType.GIVING_FEEDBACK -> givingFeedbackSteps()
            ScenarioType.SAYING_NO -> sayingNoSteps()
            ScenarioType.CONFRONTING_BEHAVIOUR -> confrontingBehaviourSteps()
            ScenarioType.ENDING_RELATIONSHIP -> endingRelationshipSteps()
            ScenarioType.APOLOGISING -> apologisingSteps()
            ScenarioType.ASKING_FOR_HELP -> askingForHelpSteps()
        }
    }

    private fun salaryNegotiationSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "We just don't have the budget for that right now. Everyone's in the same boat.",
            tip = "Stay calm and acknowledge their constraint. Then redirect: 'I understand budgets are tight. Could we discuss a timeline for when this might be possible, or explore other forms of compensation like additional PTO or a title change?'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "You're already paid fairly for your role. Let's revisit this at your next review.",
            tip = "Don't accept a vague future promise. Respond with: 'I appreciate that perspective. I'd like to understand what specific milestones would support a raise at my next review so I can work toward them intentionally.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "I'm disappointed you're bringing this up now. I thought you were happy here.",
            tip = "Separate their emotional reaction from the business conversation. Try: 'I am happy here — that's exactly why I want to have this conversation. I see a long future here and want my compensation to reflect my growing contribution.'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "I hear you. Let me look into what's possible and get back to you by next week.",
            tip = "Great outcome! Confirm the timeline: 'Thank you, I really appreciate that. Just to confirm — should I expect to hear back by [specific date]? And is there any additional information I can provide to help the process?'"
        )
    )

    private fun givingFeedbackSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "That's not fair. You're taking it out of context. Other people do the same thing.",
            tip = "Avoid getting pulled into comparisons. Stay focused: 'I hear that you see it differently. I'm not comparing you to others — I'm sharing how this specific situation affected me. Can you help me understand your perspective?'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "I think you're overreacting. It really wasn't that big of a deal.",
            tip = "Validate your own experience without escalating: 'I understand it might seem small from your side. From mine, the impact was real. I'm not asking you to agree with my reaction — just to hear it.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "I can't believe you'd say that to me. I've been working so hard and this is what I get?",
            tip = "Acknowledge their effort and emotion: 'I can see this is upsetting, and that's not my intention. I do see how hard you work. This feedback is about one specific thing, not your overall contribution.'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "Thanks for telling me. I didn't realise it came across that way. What would you suggest I do differently?",
            tip = "Reinforce the positive response: 'I really appreciate you being open to this. What I'd find helpful is [specific suggestion]. And please know you can give me feedback too — I want this to go both ways.'"
        )
    )

    private fun sayingNoSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "I can't believe you'd say no. After everything I've done for you?",
            tip = "Don't let guilt change your boundary. Respond: 'I value everything you've done, and that's separate from this specific request. I'm saying no to this, not to our relationship.'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "Fine, whatever. I'll just figure it out myself.",
            tip = "Let them have their reaction without rescuing: 'I understand you're frustrated. I trust you'll find a good solution. If there's a different way I can support you that works for me too, I'm open to hearing it.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "I really needed you on this. I'm so stressed and I don't know who else to turn to.",
            tip = "Show empathy without caving: 'I can hear how stressed you are, and I'm sorry you're going through this. My answer is still no for this specific thing, but I care about you. Would it help to brainstorm other options together?'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "I understand. Thanks for being honest with me. Is there something smaller you could help with instead?",
            tip = "This is a great response. If you can offer something smaller, do so: 'Absolutely — I could [smaller offer]. Would that be helpful?' Only offer what you genuinely can do."
        )
    )

    private fun confrontingBehaviourSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "I don't do that! You're exaggerating. Give me one example.",
            tip = "Stay specific and factual: 'I understand this might feel surprising. A specific example is [cite your prepared example]. I'm not saying you do this intentionally — I'm sharing how it lands for me.'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "You're being too sensitive. That's just how I am.",
            tip = "Don't accept 'that's just how I am' as a reason: 'I respect who you are. And I need to be honest that this specific behaviour affects me. Can we find a middle ground that works for both of us?'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "I feel attacked right now. Why are you coming at me like this?",
            tip = "Lower the temperature: 'I'm sorry it feels that way — that's not my intention. I'm bringing this up because I care about our relationship. Would it help to take a pause and come back to this?'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "I didn't realise I was doing that. Thanks for telling me. I'll work on it.",
            tip = "Appreciate their openness: 'Thank you for hearing me. I know it's not easy to receive this kind of feedback. I'm committed to working on this together, and please tell me if there's anything on my end too.'"
        )
    )

    private fun endingRelationshipSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "You can't just decide this on your own. What about everything we've built together?",
            tip = "Acknowledge the shared history without reversing your decision: 'You're right that we've built something meaningful. I'm not dismissing that. But I've reached a point where I need to be honest about where I am, even though it's painful.'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "Fine. If that's what you want, go ahead. I don't care.",
            tip = "Recognise this as a protective response: 'I understand you might need to process this. I don't expect you to be okay with it right now. I just wanted to be honest and respectful in how I communicated this.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "Please don't do this. I'll change. Just give me another chance.",
            tip = "Stay compassionate but firm: 'I hear how much this hurts, and I'm sorry. This decision isn't about you needing to change — it's about what I need. I've thought about this deeply and I need to follow through.'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "I'm sad, but I appreciate you being honest. How do you want to handle things going forward?",
            tip = "Honour their maturity: 'Thank you for hearing me with such grace. I think we should [discuss practical next steps]. I want to handle this in a way that respects both of us.'"
        )
    )

    private fun apologisingSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "An apology doesn't fix anything. You should have thought about that before.",
            tip = "Accept their anger without defending: 'You're right — an apology alone doesn't fix it. I'm not expecting forgiveness right now. I just needed you to know that I see what I did and I'm committed to doing better.'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "Whatever. It's fine. Let's just move on.",
            tip = "Don't let a dismissal become avoidance: 'I appreciate you being willing to move forward. I want to make sure you know I take this seriously, even if you're ready to move on. If it comes up again for you later, I'm open to talking about it.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "Do you have any idea how much that hurt me? I've been carrying this for weeks.",
            tip = "Listen fully without defending: 'I hear you, and I'm so sorry for the pain I caused. Please tell me everything you need to say — I want to fully understand the impact of what I did.'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "Thank you for saying that. It means a lot that you took responsibility. I forgive you.",
            tip = "Receive forgiveness gracefully: 'Thank you — that means more than I can say. I want you to know I'm going to follow through on what I said. And if I ever slip, please call me on it.'"
        )
    )

    private fun askingForHelpSteps(): List<RehearsalStep> = listOf(
        RehearsalStep(
            responseType = ResponseType.DEFENSIVE,
            otherPersonSays = "Why are you asking me? I've got my own stuff going on. Can't someone else help?",
            tip = "Acknowledge their load without withdrawing: 'I totally understand you're busy. I asked you specifically because [reason]. But if the timing doesn't work, I completely respect that. No pressure at all.'"
        ),
        RehearsalStep(
            responseType = ResponseType.DISMISSIVE,
            otherPersonSays = "I don't really have time for that. Maybe try Google?",
            tip = "Don't take it personally: 'Fair enough — I appreciate your honesty. If anything changes or if there's a smaller way you could point me in the right direction, I'd be grateful. Otherwise, no worries at all.'"
        ),
        RehearsalStep(
            responseType = ResponseType.EMOTIONAL,
            otherPersonSays = "Of course I'll help! But honestly, I'm overwhelmed too and I wish someone would help me.",
            tip = "Reciprocate the vulnerability: 'I appreciate you saying yes, and I hear that you're overwhelmed too. Let's make this work for both of us — what do you need help with? Maybe we can support each other.'"
        ),
        RehearsalStep(
            responseType = ResponseType.COOPERATIVE,
            otherPersonSays = "Sure, I'd be happy to help. When do you need this by?",
            tip = "Be clear and grateful: 'Thank you so much. I'd need it by [date]. And please let me know if that timeline doesn't work — I can be flexible. I really appreciate this.'"
        )
    )
}
