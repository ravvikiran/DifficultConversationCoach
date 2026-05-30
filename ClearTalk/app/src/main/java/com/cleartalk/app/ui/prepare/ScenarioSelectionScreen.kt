package com.cleartalk.app.ui.prepare

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.cleartalk.app.model.ScenarioLibrary
import com.cleartalk.app.model.ScenarioType
import com.cleartalk.app.ui.components.ScenarioCard
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.theme.Spacing
import kotlinx.coroutines.delay

@Composable
fun ScenarioSelectionScreen(
    onScenarioSelected: (ScenarioType) -> Unit
) {
    var showItems by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        showItems = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Spacing.xl)
    ) {
        Spacer(modifier = Modifier.height(Spacing.xxl))

        Text(
            text = "What conversation\nare you preparing for?",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = Spacing.xs)
        )

        Spacer(modifier = Modifier.height(Spacing.sm))

        Text(
            text = "Choose a scenario and we'll help you build a script.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = Spacing.xs)
        )

        Spacer(modifier = Modifier.height(Spacing.xxl))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            itemsIndexed(ScenarioLibrary.scenarios) { index, scenario ->
                AnimatedVisibility(
                    visible = showItems,
                    enter = fadeIn(
                        tween(
                            ClearTalkMotion.DURATION_MEDIUM,
                            delayMillis = index * 60
                        )
                    ) + slideInVertically(
                        initialOffsetY = { 30 },
                        animationSpec = tween(
                            ClearTalkMotion.DURATION_MEDIUM,
                            delayMillis = index * 60
                        )
                    )
                ) {
                    ScenarioCard(
                        scenario = scenario,
                        onClick = { onScenarioSelected(scenario.type) }
                    )
                }
            }
            item {
                Spacer(modifier = Modifier.height(Spacing.xxl))
            }
        }
    }
}
