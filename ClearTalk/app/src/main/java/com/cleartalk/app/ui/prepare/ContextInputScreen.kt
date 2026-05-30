package com.cleartalk.app.ui.prepare

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleartalk.app.model.ScenarioLibrary
import com.cleartalk.app.model.ScenarioType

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

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = { Text(scenario.title) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Framework: ${scenario.framework}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Fill in the details below to generate your personalised script.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            scenario.fields.forEach { field ->
                OutlinedTextField(
                    value = inputs[field.key] ?: "",
                    onValueChange = { inputs[field.key] = it },
                    label = { Text(field.label) },
                    placeholder = { Text(field.hint) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = if (field.isMultiLine) 3 else 1,
                    maxLines = if (field.isMultiLine) 5 else 1
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.generateScript(scenarioType, inputs.toMap())
                    onScriptGenerated()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = scenario.fields.all { field ->
                    inputs[field.key]?.isNotBlank() == true
                }
            ) {
                Text("Generate Script")
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
