package com.cleartalk.app.ui.prepare

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleartalk.app.data.local.entity.SavedConversation
import com.cleartalk.app.data.repository.ConversationRepository
import com.cleartalk.app.engine.ScriptEngine
import com.cleartalk.app.engine.ScoringEngine
import com.cleartalk.app.engine.ToneChecker
import com.cleartalk.app.model.ConversationScore
import com.cleartalk.app.model.ConversationScript
import com.cleartalk.app.model.ScenarioType
import com.cleartalk.app.model.ToneIssue
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PrepareViewModel @Inject constructor(
    private val scriptEngine: ScriptEngine,
    private val scoringEngine: ScoringEngine,
    private val toneChecker: ToneChecker,
    private val repository: ConversationRepository
) : ViewModel() {

    private val gson = Gson()

    private val _currentScript = MutableStateFlow<ConversationScript?>(null)
    val currentScript: StateFlow<ConversationScript?> = _currentScript.asStateFlow()

    private val _currentScenarioType = MutableStateFlow<ScenarioType?>(null)
    val currentScenarioType: StateFlow<ScenarioType?> = _currentScenarioType.asStateFlow()

    private val _currentInputs = MutableStateFlow<Map<String, String>>(emptyMap())
    val currentInputs: StateFlow<Map<String, String>> = _currentInputs.asStateFlow()

    private val _currentScore = MutableStateFlow<ConversationScore?>(null)
    val currentScore: StateFlow<ConversationScore?> = _currentScore.asStateFlow()

    private val _toneIssues = MutableStateFlow<List<ToneIssue>>(emptyList())
    val toneIssues: StateFlow<List<ToneIssue>> = _toneIssues.asStateFlow()

    private val _rehearsalStepsCompleted = MutableStateFlow(0)
    val rehearsalStepsCompleted: StateFlow<Int> = _rehearsalStepsCompleted.asStateFlow()

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess.asStateFlow()

    fun generateScript(scenarioType: ScenarioType, inputs: Map<String, String>) {
        _currentScenarioType.value = scenarioType
        _currentInputs.value = inputs
        viewModelScope.launch(Dispatchers.Default) {
            val script = scriptEngine.generateScript(scenarioType, inputs)
            _currentScript.value = script
            val issues = toneChecker.checkTone(script.fullScript)
            _toneIssues.value = issues
            // Calculate score after tone issues are set
            val totalSteps = 4
            _currentScore.value = scoringEngine.calculateScore(
                scenarioType = scenarioType,
                inputs = inputs,
                toneIssues = issues,
                rehearsalStepsCompleted = _rehearsalStepsCompleted.value,
                totalRehearsalSteps = totalSteps
            )
        }
    }

    fun updateRehearsalProgress(stepsCompleted: Int) {
        _rehearsalStepsCompleted.value = stepsCompleted
        updateScore()
    }

    private fun updateScore() {
        val scenarioType = _currentScenarioType.value ?: return
        val inputs = _currentInputs.value
        val issues = _toneIssues.value
        val rehearsalCompleted = _rehearsalStepsCompleted.value
        val totalSteps = 4 // Each scenario has 4 rehearsal steps

        _currentScore.value = scoringEngine.calculateScore(
            scenarioType = scenarioType,
            inputs = inputs,
            toneIssues = issues,
            rehearsalStepsCompleted = rehearsalCompleted,
            totalRehearsalSteps = totalSteps
        )
    }

    fun saveConversation(title: String) {
        val script = _currentScript.value ?: return
        val scenarioType = _currentScenarioType.value ?: return
        val inputs = _currentInputs.value
        val score = _currentScore.value

        viewModelScope.launch {
            val conversation = SavedConversation(
                title = title,
                scenarioType = scenarioType.name,
                scriptContent = gson.toJson(script),
                userInputs = gson.toJson(inputs),
                overallScore = score?.overallScore ?: 0,
                completenessScore = score?.completenessScore ?: 0,
                toneScore = score?.toneScore ?: 0,
                rehearsalScore = score?.rehearsalScore ?: 0,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            repository.saveConversation(conversation)
            _saveSuccess.value = true
        }
    }

    fun resetSaveSuccess() {
        _saveSuccess.value = false
    }

    /**
     * Reset all state when starting a new conversation preparation.
     * Fixes the stale state bug where old data persisted across sessions.
     */
    fun resetState() {
        _currentScript.value = null
        _currentScenarioType.value = null
        _currentInputs.value = emptyMap()
        _currentScore.value = null
        _toneIssues.value = emptyList()
        _rehearsalStepsCompleted.value = 0
        _saveSuccess.value = false
    }
}
