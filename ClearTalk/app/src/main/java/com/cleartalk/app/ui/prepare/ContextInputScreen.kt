package com.cleartalk.app.ui.prepare

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.model.ScenarioLibrary
import com.cleartalk.app.model.ScenarioType
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.Spacing
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContextInputScreen(
    scenarioTypeName: String,
    onScriptGenerated: () -> Unit,
    onBack: () -> Unit,
    viewModel: PrepareViewModel = hiltViewModel()
) {
    val scenarioType = try {
        ScenarioType.valueOf(scenarioTypeName)
    } catch (e: IllegalArgumentException) {
        ScenarioType.SALARY_NEGOTIATION
    }

    val scenario = ScenarioLibrary.getScenario(scenarioType)
    val inputs = remember { mutableStateMapOf<String, String>() }
    var showFields by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(150)
        showFields = true
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = scenario.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = scenario.framework,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
                .padding(horizontal = Spacing.xl, vertical = Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            AnimatedVisibility(
                visible = showFields,
                enter = fadeIn(tween(ClearTalkMotion.DURATION_MEDIUM))
            ) {
                Text(
                    text = "Fill in the details below. The more specific you are, the more personalised your script will be.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(Spacing.sm))

            scenario.fields.forEachIndexed { index, field ->
                AnimatedVisibility(
                    visible = showFields,
                    enter = fadeIn(
                        tween(ClearTalkMotion.DURATION_MEDIUM, delayMillis = index * 80)
                    ) + slideInVertically(
                        initialOffsetY = { 20 },
                        animationSpec = tween(ClearTalkMotion.DURATION_MEDIUM, delayMillis = index * 80)
                    )
                ) {
                    OutlinedTextField(
                        value = inputs[field.key] ?: "",
                        onValueChange = { inputs[field.key] = it },
                        label = { Text(field.label) },
                        placeholder = {
                            Text(
                                field.hint,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = if (field.isMultiLine) 3 else 1,
                        maxLines = if (field.isMultiLine) 6 else 2,
                        shape = RoundedCornerShape(Radius.md),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.lg))

            Button(
                onClick = {
                    viewModel.generateScript(scenarioType, inputs.toMap())
                    onScriptGenerated()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = scenario.fields.all { field ->
                    inputs[field.key]?.isNotBlank() == true
                },
                shape = RoundedCornerShape(Radius.md),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    "Generate My Script",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(Spacing.xxxl))
        }
    }
}
