package com.cleartalk.app.ui.prepare

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.ui.components.ScriptCard
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.Spacing
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScriptResultScreen(
    onStartRehearsal: () -> Unit,
    onBack: () -> Unit,
    viewModel: PrepareViewModel = hiltViewModel()
) {
    val script by viewModel.currentScript.collectAsState()
    val score by viewModel.currentScore.collectAsState()
    val saveSuccess by viewModel.saveSuccess.collectAsState()
    var showSaveDialog by remember { mutableStateOf(false) }
    var saveTitle by remember { mutableStateOf("") }
    var showContent by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        showContent = true
    }

    if (saveSuccess) {
        viewModel.resetSaveSuccess()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = { Text("Your Script", style = MaterialTheme.typography.titleMedium) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                IconButton(onClick = { showSaveDialog = true }) {
                    Icon(Icons.Outlined.BookmarkBorder, contentDescription = "Save")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        script?.let { currentScript ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = Spacing.xl)
            ) {
                // Score card with animation
                AnimatedVisibility(
                    visible = showContent,
                    enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM)) +
                        slideInVertically(
                            initialOffsetY = { -20 },
                            animationSpec = tween(ClearTalkMotion.DURATION_MEDIUM)
                        )
                ) {
                    score?.let { currentScore ->
                        ScoreSection(currentScore.overallScore, currentScore.completenessScore, currentScore.toneScore, currentScore.rehearsalScore)
                    }
                }

                Spacer(modifier = Modifier.height(Spacing.xxl))

                // Framework badge
                AnimatedVisibility(
                    visible = showContent,
                    enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM, delayMillis = 150))
                ) {
                    Column {
                        Text(
                            text = "Using ${currentScript.frameworkName} framework",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(Spacing.xl))

                        // Document-style script sections
                        ScriptCard(
                            label = "Opening",
                            content = currentScript.opening,
                            sectionNumber = 1
                        )

                        Spacer(modifier = Modifier.height(Spacing.lg))

                        ScriptCard(
                            label = "Main Body",
                            content = currentScript.body,
                            sectionNumber = 2
                        )

                        Spacer(modifier = Modifier.height(Spacing.lg))

                        ScriptCard(
                            label = "Closing",
                            content = currentScript.closing,
                            sectionNumber = 3
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Spacing.xxxl))

                // Action buttons
                AnimatedVisibility(
                    visible = showContent,
                    enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM, delayMillis = 300))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        OutlinedButton(
                            onClick = { showSaveDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(Radius.md),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Text("Save", style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = onStartRehearsal,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(Radius.md),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text("Rehearse", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(Spacing.huge))
            }
        } ?: run {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(Spacing.xxl),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "📝",
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(Spacing.lg))
                Text(
                    text = "No script generated yet",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(Spacing.sm))
                Text(
                    text = "Go back and fill in your context to generate a personalised script.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = {
                Text(
                    "Save Conversation",
                    style = MaterialTheme.typography.headlineMedium
                )
            },
            text = {
                OutlinedTextField(
                    value = saveTitle,
                    onValueChange = { saveTitle = it },
                    label = { Text("Give it a name") },
                    placeholder = { Text("e.g. Salary talk with manager") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Radius.md)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (saveTitle.isNotBlank()) {
                            viewModel.saveConversation(saveTitle)
                            showSaveDialog = false
                            saveTitle = ""
                        }
                    }
                ) {
                    Text("Save", style = MaterialTheme.typography.labelLarge)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel")
                }
            },
            shape = RoundedCornerShape(Radius.xl)
        )
    }
}

@Composable
private fun ScoreSection(
    overallScore: Int,
    completenessScore: Int,
    toneScore: Int,
    rehearsalScore: Int
) {
    val animatedProgress by animateFloatAsState(
        targetValue = overallScore / 100f,
        animationSpec = tween(ClearTalkMotion.DURATION_LONG),
        label = "scoreProgress"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.lg),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Preparation Score",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = "$overallScore",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "out of 100",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(Spacing.lg))
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.15f)
            )
            Spacer(modifier = Modifier.height(Spacing.lg))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ScoreDetail("Completeness", completenessScore)
                ScoreDetail("Tone", toneScore)
                ScoreDetail("Rehearsal", rehearsalScore)
            }
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = "Complete the rehearsal to improve your score",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun ScoreDetail(label: String, score: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "$score",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
        )
    }
}
