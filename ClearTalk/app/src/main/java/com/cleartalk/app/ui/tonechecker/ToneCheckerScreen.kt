package com.cleartalk.app.ui.tonechecker

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.model.ToneIssueType
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToneCheckerScreen(
    onBack: () -> Unit,
    viewModel: ToneCheckerViewModel = hiltViewModel()
) {
    val inputText by viewModel.inputText.collectAsState()
    val issues by viewModel.issues.collectAsState()
    val hasChecked by viewModel.hasChecked.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = { Text("Tone Checker", style = MaterialTheme.typography.titleMedium) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                if (inputText.isNotEmpty()) {
                    IconButton(onClick = { viewModel.clear() }) {
                        Icon(Icons.Outlined.Close, contentDescription = "Clear")
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.xl, vertical = Spacing.lg)
        ) {
            Text(
                text = "Check your tone",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Spacing.sm))

            Text(
                text = "Paste or type what you plan to say. We'll flag aggressive or passive language and suggest alternatives.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Spacing.xxl))

            OutlinedTextField(
                value = inputText,
                onValueChange = { viewModel.updateText(it) },
                label = { Text("Your message") },
                placeholder = {
                    Text(
                        "Type or paste what you plan to say…",
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                maxLines = 10,
                shape = RoundedCornerShape(Radius.md),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.height(Spacing.xl))

            Button(
                onClick = { viewModel.checkTone() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                enabled = inputText.isNotBlank(),
                shape = RoundedCornerShape(Radius.md),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Check Tone", style = MaterialTheme.typography.labelLarge)
            }

            Spacer(modifier = Modifier.height(Spacing.xxl))

            // Results
            AnimatedVisibility(
                visible = hasChecked,
                enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM)) +
                    slideInVertically(
                        initialOffsetY = { 20 },
                        animationSpec = tween(ClearTalkMotion.DURATION_MEDIUM)
                    )
            ) {
                Column {
                    if (issues.isEmpty()) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(Radius.lg),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Column(modifier = Modifier.padding(Spacing.xl)) {
                                Text(
                                    text = "✓ Looking good",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(modifier = Modifier.height(Spacing.xs))
                                Text(
                                    text = "No tone issues found. Your message sounds balanced and clear.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    } else {
                        Text(
                            text = "${issues.size} issue${if (issues.size > 1) "s" else ""} found",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(Spacing.lg))

                        Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                            issues.forEach { issue ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(Radius.md),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        when (issue.issueType) {
                                            ToneIssueType.AGGRESSIVE -> MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
                                            ToneIssueType.PASSIVE -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
                                        }
                                    ),
                                    colors = CardDefaults.cardColors(
                                        containerColor = when (issue.issueType) {
                                            ToneIssueType.AGGRESSIVE -> MaterialTheme.colorScheme.errorContainer
                                            ToneIssueType.PASSIVE -> MaterialTheme.colorScheme.secondaryContainer
                                        }
                                    )
                                ) {
                                    Column(modifier = Modifier.padding(Spacing.lg)) {
                                        Text(
                                            text = when (issue.issueType) {
                                                ToneIssueType.AGGRESSIVE -> "⚠️ Aggressive"
                                                ToneIssueType.PASSIVE -> "💤 Too passive"
                                            },
                                            style = MaterialTheme.typography.labelLarge,
                                            color = when (issue.issueType) {
                                                ToneIssueType.AGGRESSIVE -> MaterialTheme.colorScheme.onErrorContainer
                                                ToneIssueType.PASSIVE -> MaterialTheme.colorScheme.onSecondaryContainer
                                            }
                                        )
                                        Spacer(modifier = Modifier.height(Spacing.sm))
                                        Text(
                                            text = "\"${issue.originalPhrase}\"",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(Spacing.xs))
                                        Row {
                                            Text(
                                                text = "Try: ",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Text(
                                                text = "\"${issue.suggestedReplacement}\"",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.huge))
        }
    }
}
