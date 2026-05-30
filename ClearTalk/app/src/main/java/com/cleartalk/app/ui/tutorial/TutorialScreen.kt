package com.cleartalk.app.ui.tutorial

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.model.ToneIssueType
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.Spacing

@Composable
fun TutorialScreen(
    onTutorialComplete: () -> Unit,
    viewModel: TutorialViewModel = hiltViewModel()
) {
    val currentPage by viewModel.currentPage.collectAsState()
    val progress by animateFloatAsState(
        targetValue = (currentPage + 1).toFloat() / viewModel.totalPages,
        animationSpec = tween(ClearTalkMotion.DURATION_MEDIUM),
        label = "tutorialProgress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Spacing.xxl, vertical = Spacing.lg)
    ) {
        // Progress bar
        Spacer(modifier = Modifier.height(Spacing.lg))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        )

        Spacer(modifier = Modifier.height(Spacing.sm))

        // Skip button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = {
                viewModel.skipTutorial()
                onTutorialComplete()
            }) {
                Text(
                    "Skip",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Page content with transitions
        AnimatedContent(
            targetState = currentPage,
            transitionSpec = {
                if (targetState > initialState) {
                    (slideInHorizontally { it / 3 } + fadeIn()) togetherWith
                        (slideOutHorizontally { -it / 3 } + fadeOut())
                } else {
                    (slideInHorizontally { -it / 3 } + fadeIn()) togetherWith
                        (slideOutHorizontally { it / 3 } + fadeOut())
                }
            },
            modifier = Modifier.weight(1f),
            label = "tutorialPages"
        ) { page ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (page) {
                    0 -> WelcomePage()
                    1 -> HowItWorksPage()
                    2 -> ScenarioPage()
                    3 -> ScriptPage()
                    4 -> ToneExercisePage(viewModel)
                    5 -> RehearsalPage()
                    6 -> ReadyPage()
                }
            }
        }

        // Page indicators
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.md),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(viewModel.totalPages) { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .size(if (index == currentPage) 8.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == currentPage) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )
                )
            }
        }

        // Navigation buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.md),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            if (currentPage > 0) {
                OutlinedButton(
                    onClick = { viewModel.previousPage() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(Radius.md),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text("Back", style = MaterialTheme.typography.labelLarge)
                }
            } else {
                Spacer(modifier = Modifier.weight(1f))
            }

            if (currentPage < viewModel.totalPages - 1) {
                Button(
                    onClick = { viewModel.nextPage() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(Radius.md),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Next", style = MaterialTheme.typography.labelLarge)
                }
            } else {
                Button(
                    onClick = {
                        viewModel.completeTutorial()
                        onTutorialComplete()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(Radius.md),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Get Started", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

// ─── Page 1: Welcome ───────────────────────────────────────────────
@Composable
private fun WelcomePage() {
    Spacer(modifier = Modifier.height(Spacing.huge))
    Text(text = "👋", style = MaterialTheme.typography.displayLarge)
    Spacer(modifier = Modifier.height(Spacing.xxl))
    Text(
        text = "Welcome to\nClearTalk",
        style = MaterialTheme.typography.displayMedium,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.lg))
    Text(
        text = "Your personal coach for difficult conversations. We'll help you prepare, practice, and feel confident before any tough talk.",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxxl))
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(Spacing.xl)) {
            Text(
                text = "What you'll learn:",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(Spacing.md))
            listOf(
                "How to pick the right scenario",
                "How the script builder works",
                "Try the tone checker yourself",
                "How rehearsal mode prepares you"
            ).forEach { item ->
                Row(modifier = Modifier.padding(vertical = Spacing.xs)) {
                    Text("→  ", color = MaterialTheme.colorScheme.primary)
                    Text(
                        item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

// ─── Page 2: How It Works ──────────────────────────────────────────
@Composable
private fun HowItWorksPage() {
    Spacer(modifier = Modifier.height(Spacing.xxxl))
    Text(
        text = "How ClearTalk Works",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.lg))
    Text(
        text = "Four simple steps to feel prepared",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxxl))

    val steps = listOf(
        Triple("1", "Choose a Scenario", "Pick the type of conversation you're facing — salary talk, giving feedback, saying no, and more."),
        Triple("2", "Fill in Context", "Answer 4-5 simple questions about your specific situation."),
        Triple("3", "Get Your Script", "We generate a personalised script using proven communication frameworks."),
        Triple("4", "Rehearse & Refine", "Practice with simulated responses and check your tone before the real thing.")
    )

    steps.forEach { (number, title, description) ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.md),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.width(Spacing.lg))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(Spacing.xs))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// ─── Page 3: Scenarios ─────────────────────────────────────────────
@Composable
private fun ScenarioPage() {
    Spacer(modifier = Modifier.height(Spacing.xxxl))
    Text(
        text = "7 Scenarios Covered",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.sm))
    Text(
        text = "Each uses a proven communication framework",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxl))

    val scenarios = listOf(
        Triple("💰", "Salary Negotiation", "BATNA framework"),
        Triple("💬", "Giving Feedback", "SBI framework"),
        Triple("🚫", "Saying No", "I feel / I need / I request"),
        Triple("⚡", "Confronting Behaviour", "COIN framework"),
        Triple("💔", "Ending a Relationship", "Compassionate honesty"),
        Triple("🙏", "Apologising", "Acknowledge → Responsibility → Amends"),
        Triple("🤝", "Asking for Help", "Clear & reciprocal")
    )

    scenarios.forEach { (emoji, title, framework) ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.xs),
            shape = RoundedCornerShape(Radius.md),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Row(
                modifier = Modifier.padding(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = emoji, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.width(Spacing.md))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = framework,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

// ─── Page 4: Script Builder ────────────────────────────────────────
@Composable
private fun ScriptPage() {
    Spacer(modifier = Modifier.height(Spacing.xxxl))
    Text(
        text = "Your Script, Personalised",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.lg))
    Text(
        text = "We take your specific details and build a structured script you can actually use. Here's an example:",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxl))

    // Example script preview
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(Spacing.xl)) {
            Text(
                text = "OPENING",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = "\"I'd like to discuss my compensation. I've been with the company for 3 years and I'm proud of what I've contributed.\"",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(Spacing.lg))
            Text(
                text = "MAIN BODY",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = "\"My strongest contribution has been leading the product redesign that increased retention by 40%...\"",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }

    Spacer(modifier = Modifier.height(Spacing.xl))
    Text(
        text = "Each script has three parts: Opening, Body, and Closing — structured using the framework best suited to your scenario.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
}

// ─── Page 5: Interactive Tone Exercise ─────────────────────────────
@Composable
private fun ToneExercisePage(viewModel: TutorialViewModel) {
    val exerciseText by viewModel.exerciseText.collectAsState()
    val exerciseResults by viewModel.exerciseResults.collectAsState()
    val hasTriedExercise by viewModel.hasTriedExercise.collectAsState()

    Spacer(modifier = Modifier.height(Spacing.xxl))
    Text(
        text = "🎯 Try It Yourself",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.sm))
    Text(
        text = "The Tone Checker flags aggressive or passive language. Try typing something below, or tap an example:",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xl))

    // Example buttons
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        OutlinedButton(
            onClick = { viewModel.tryExampleText("You always ignore my emails and you never listen to me.") },
            shape = RoundedCornerShape(Radius.full),
            modifier = Modifier.weight(1f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
        ) {
            Text("Aggressive", style = MaterialTheme.typography.labelSmall)
        }
        OutlinedButton(
            onClick = { viewModel.tryExampleText("I'm sorry but I just wanted to maybe ask if that's okay with you.") },
            shape = RoundedCornerShape(Radius.full),
            modifier = Modifier.weight(1f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
        ) {
            Text("Passive", style = MaterialTheme.typography.labelSmall)
        }
        OutlinedButton(
            onClick = { viewModel.tryExampleText("I'd like to discuss how we can improve our communication going forward.") },
            shape = RoundedCornerShape(Radius.full),
            modifier = Modifier.weight(1f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
        ) {
            Text("Balanced", style = MaterialTheme.typography.labelSmall)
        }
    }

    Spacer(modifier = Modifier.height(Spacing.lg))

    // Text input
    OutlinedTextField(
        value = exerciseText,
        onValueChange = { viewModel.updateExerciseText(it) },
        placeholder = { Text("Type something here…") },
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        maxLines = 4,
        shape = RoundedCornerShape(Radius.md),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        )
    )

    Spacer(modifier = Modifier.height(Spacing.md))

    Button(
        onClick = { viewModel.runExercise() },
        modifier = Modifier.fillMaxWidth().height(44.dp),
        enabled = exerciseText.isNotBlank(),
        shape = RoundedCornerShape(Radius.md)
    ) {
        Text("Check My Tone", style = MaterialTheme.typography.labelLarge)
    }

    // Results
    AnimatedVisibility(visible = hasTriedExercise) {
        Column(modifier = Modifier.padding(top = Spacing.lg)) {
            if (exerciseResults.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Radius.md),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Text(
                        text = "✓ No issues found — sounds balanced!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(Spacing.lg)
                    )
                }
            } else {
                Text(
                    text = "${exerciseResults.size} issue${if (exerciseResults.size > 1) "s" else ""} found:",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(Spacing.sm))
                exerciseResults.forEach { issue ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Spacing.xs),
                        shape = RoundedCornerShape(Radius.sm),
                        colors = CardDefaults.cardColors(
                            containerColor = when (issue.issueType) {
                                ToneIssueType.AGGRESSIVE -> MaterialTheme.colorScheme.errorContainer
                                ToneIssueType.PASSIVE -> MaterialTheme.colorScheme.secondaryContainer
                            }
                        ),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(Spacing.md)) {
                            Text(
                                text = "\"${issue.originalPhrase}\" → \"${issue.suggestedReplacement}\"",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(Spacing.md))
            Text(
                text = "This is exactly what the Tone Checker does in the full app!",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// ─── Page 6: Rehearsal Mode ────────────────────────────────────────
@Composable
private fun RehearsalPage() {
    Spacer(modifier = Modifier.height(Spacing.xxxl))
    Text(
        text = "Practice Makes Prepared",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.lg))
    Text(
        text = "After your script is ready, Rehearsal Mode simulates how the other person might respond — so nothing catches you off guard.",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxl))

    // Simulated rehearsal card
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(Spacing.xl)) {
            Text(
                text = "🛡️ Defensive Response",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(Spacing.md))
            Text(
                text = "\"We just don't have the budget for that right now. Everyone's in the same boat.\"",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }

    Spacer(modifier = Modifier.height(Spacing.lg))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(Spacing.xl)) {
            Text(
                text = "💡 Guidance",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = "Stay calm and acknowledge their constraint. Then redirect: 'Could we discuss a timeline, or explore other forms of compensation?'",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }

    Spacer(modifier = Modifier.height(Spacing.xl))
    Text(
        text = "You'll practice 4 response types: Defensive, Dismissive, Emotional, and Cooperative — each with specific guidance.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
}

// ─── Page 7: Ready ─────────────────────────────────────────────────
@Composable
private fun ReadyPage() {
    Spacer(modifier = Modifier.height(Spacing.huge))
    Text(text = "🌟", style = MaterialTheme.typography.displayLarge)
    Spacer(modifier = Modifier.height(Spacing.xxl))
    Text(
        text = "You're Ready",
        style = MaterialTheme.typography.displayMedium,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.lg))
    Text(
        text = "You now know everything you need to start preparing for your next conversation with confidence.",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(Spacing.xxxl))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(Spacing.xl)) {
            Text(
                text = "Quick reminders:",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(Spacing.md))
            listOf(
                "Everything is offline — your data never leaves your device",
                "No login needed — start using immediately",
                "Save conversations to revisit before the real talk",
                "Export & share your progress via email anytime",
                "You can replay this tutorial from the Home screen"
            ).forEach { item ->
                Row(modifier = Modifier.padding(vertical = Spacing.xs)) {
                    Text("✓  ", color = MaterialTheme.colorScheme.primary)
                    Text(
                        item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
