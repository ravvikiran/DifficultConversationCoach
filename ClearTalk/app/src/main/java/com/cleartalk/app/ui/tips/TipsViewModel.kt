package com.cleartalk.app.ui.tips

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class TipsViewModel @Inject constructor() : ViewModel() {

    data class Tip(
        val icon: String,
        val title: String,
        val summary: String,
        val details: List<String>
    )

    private val _tips = MutableStateFlow(getTipsLibrary())
    val tips: StateFlow<List<Tip>> = _tips.asStateFlow()

    private fun getTipsLibrary(): List<Tip> = listOf(
        Tip(
            icon = "🧘",
            title = "How to Stay Calm When They Get Defensive",
            summary = "Techniques for maintaining composure when the other person pushes back.",
            details = listOf(
                "Take a slow breath before responding. Even 3 seconds of pause can prevent a reactive response.",
                "Remind yourself: their defensiveness is about their discomfort, not about you being wrong.",
                "Use a grounding phrase like 'I hear you' before continuing your point.",
                "Lower your voice slightly — it signals calm and often de-escalates the other person too.",
                "If you feel your heart racing, it's okay to say 'Let me think about that for a moment.'"
            )
        ),
        Tip(
            icon = "🧊",
            title = "What to Do If You Freeze Mid-Conversation",
            summary = "Recovery strategies when your mind goes blank during a tough talk.",
            details = listOf(
                "It's completely normal to freeze. Your brain is trying to protect you — acknowledge it internally.",
                "Buy time with: 'That's an important point. Let me gather my thoughts.'",
                "Return to your prepared script mentally. Even remembering one key phrase can restart your flow.",
                "If you truly can't continue, it's okay to say: 'I want to give this the attention it deserves. Can we pause and come back to this?'",
                "After the conversation, don't beat yourself up. Freezing is a sign you care about getting it right."
            )
        ),
        Tip(
            icon = "🪞",
            title = "Body Language Basics for Difficult Conversations",
            summary = "Non-verbal cues that support your words and build trust.",
            details = listOf(
                "Maintain gentle eye contact — not staring, but showing you're present and engaged.",
                "Keep your arms uncrossed and your posture open. Closed body language signals defensiveness.",
                "Lean slightly forward to show interest. Leaning back can seem dismissive.",
                "Nod occasionally to show you're listening, even if you disagree with what's being said.",
                "Match your facial expression to your words. Saying 'I care about this' with a blank face sends mixed signals."
            )
        ),
        Tip(
            icon = "🚪",
            title = "How to End a Conversation Cleanly",
            summary = "Wrapping up difficult talks without leaving things unresolved.",
            details = listOf(
                "Summarise what was discussed: 'So we've agreed that...' This prevents misunderstandings later.",
                "Name the next step, even if it's small: 'Let's check in about this next Tuesday.'",
                "Thank them for the conversation: 'I appreciate you hearing me out' — even if it was hard.",
                "If nothing was resolved, acknowledge it honestly: 'I know we didn't solve this today, but I'm glad we started talking.'",
                "End on a human note. A simple 'Take care' or 'I value this relationship' goes a long way."
            )
        ),
        Tip(
            icon = "💭",
            title = "Managing Your Own Emotions Before a Hard Talk",
            summary = "Preparation techniques to enter the conversation grounded and clear.",
            details = listOf(
                "Write down your key points beforehand. Having a script (even rough) reduces anxiety significantly.",
                "Do a 'worst case' exercise: What's the worst that could happen? Usually it's less catastrophic than your anxiety suggests.",
                "Move your body before the conversation — a short walk, stretching, or even shaking your hands can release tension.",
                "Set an intention: 'My goal is to be honest and respectful' gives you an anchor when emotions rise.",
                "Remind yourself that discomfort is not danger. Feeling nervous means you care — that's a strength."
            )
        ),
        Tip(
            icon = "👂",
            title = "How to Listen Actively During Conflict",
            summary = "Listening skills that de-escalate tension and build understanding.",
            details = listOf(
                "Resist the urge to plan your response while they're talking. Focus fully on their words first.",
                "Reflect back what you hear: 'It sounds like you're feeling...' This shows you're trying to understand, not just waiting to talk.",
                "Ask clarifying questions: 'Can you tell me more about that?' shows genuine interest in their perspective.",
                "Notice what they're NOT saying. Sometimes the real issue is underneath the surface complaint.",
                "Validate their emotion even if you disagree with their conclusion: 'I can see why that would be frustrating' doesn't mean 'you're right.'"
            )
        )
    )
}
