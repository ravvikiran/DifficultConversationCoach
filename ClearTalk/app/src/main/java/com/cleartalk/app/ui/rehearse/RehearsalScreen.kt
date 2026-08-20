package com.cleartalk.app.ui.rehearse

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.model.ResponseType
import com.cleartalk.app.ui.prepare.PrepareViewModel
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.Spacing

@Composable
fun RehearsalScreen(
    prepareViewModel: PrepareViewModel,
    rehearsalViewModel: RehearsalViewModel = hiltViewModel()
) {
    val scenarioType by prepareViewModel.currentScenarioType.collectAsState()
    val steps by rehearsalViewModel.steps.collectAsState()
    val currentStepIndex by rehearsalViewModel.currentStepIndex.collectAsState()
    val showTip by rehearsalViewModel.showTip.collectAsState()

    LaunchedEffect(scenarioType) {
        scenarioType?.let {
            rehearsalViewModel.loadRehearsal(it)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            prepareViewModel.updateRehearsalProgress(rehearsalViewModel.getStepsCompleted())
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Spacing.xl)
    ) {
        Spacer(modifier = Modifier.height(Spacing.xxl))

        if (steps.isEmpty()) {
            // Empty state
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(Spacing.xxl),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎭",
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(Spacing.xl))
                Text(
                    text = "Ready to rehearse",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(Spacing.sm))
                Text(
                    text = "Generate a script first, then come here to practice handling different responses.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            val currentStep = steps.getOrNull(currentStepIndex)
            if (currentStep == null) {
                // Defensive: shouldn't happen, but show a message instead of crashing
                Text(
                    text = "Unable to load rehearsal step.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(Spacing.xl)
                )
            } else {
            val animatedProgress by animateFloatAsState(
                targetValue = (currentStepIndex + 1).toFloat() / steps.size,
                animationSpec = tween(ClearTalkMotion.DURATION_MEDIUM),
                label = "rehearsalProgress"
            )

            // Header
            Text(
                text = "Rehearsal",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Spacing.lg))

            // Progress
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            )

            Spacer(modifier = Modifier.height(Spacing.sm))

            Text(
                text = "Response ${currentStepIndex + 1} of ${steps.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Spacing.xl))

            // Animated content for step transitions
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                // Response type
                val responseLabel = when (currentStep.responseType) {
                    ResponseType.DEFENSIVE -> "🛡️ Defensive Response"
                    ResponseType.DISMISSIVE -> "🙄 Dismissive Response"
                    ResponseType.EMOTIONAL -> "😢 Emotional Response"
                    ResponseType.COOPERATIVE -> "🤝 Cooperative Response"
                }

                Text(
                    text = responseLabel,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(Spacing.lg))

                // What the other person says
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Radius.lg),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(Spacing.xl)) {
                        Text(
                            text = "They say:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(Spacing.md))
                        Text(
                            text = "\"${currentStep.otherPersonSays}\"",
                            style = MaterialTheme.typography.bodyLarge,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Spacing.xl))

                // Tip toggle
                OutlinedButton(
                    onClick = { rehearsalViewModel.toggleTip() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Radius.md),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                ) {
                    Icon(
                        Icons.Outlined.Lightbulb,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.padding(Spacing.xs))
                    Text(
                        if (showTip) "Hide guidance" else "Show guidance",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                // Tip content
                AnimatedVisibility(
                    visible = showTip,
                    enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM)),
                    exit = fadeOut(tween(ClearTalkMotion.DURATION_SHORT))
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = Spacing.md),
                        shape = RoundedCornerShape(Radius.lg),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(modifier = Modifier.padding(Spacing.xl)) {
                            Text(
                                text = "💡 How to respond",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(Spacing.md))
                            Text(
                                text = currentStep.tip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                // Completion card
                if (rehearsalViewModel.isLastStep()) {
                    Spacer(modifier = Modifier.height(Spacing.xl))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(Radius.lg),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(Spacing.xl),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎉 Rehearsal Complete",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(Spacing.xs))
                            Text(
                                text = "You've practiced all response types. Your score has been updated.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(Spacing.xxl))
            }

            // Navigation buttons — pinned at bottom
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Spacing.lg),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                OutlinedButton(
                    onClick = { rehearsalViewModel.previousStep() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    enabled = !rehearsalViewModel.isFirstStep(),
                    shape = RoundedCornerShape(Radius.md),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, Modifier.size(18.dp))
                    Spacer(modifier = Modifier.padding(Spacing.xs))
                    Text("Previous", style = MaterialTheme.typography.labelLarge)
                }
                Button(
                    onClick = { rehearsalViewModel.nextStep() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    enabled = !rehearsalViewModel.isLastStep(),
                    shape = RoundedCornerShape(Radius.md),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Next", style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.padding(Spacing.xs))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, Modifier.size(18.dp))
                }
            }
            } // end else (currentStep != null)
        }
    }
}